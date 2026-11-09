// this file is @generated
use super::scheduled_run_status::ScheduledRunStatus;

/// A saved query's cron schedule and everything about its scheduled
/// execution — grouped into one type so "does this query have a schedule"
/// and "what's its run state" can't drift apart into independently optional
/// columns that are only ever meaningful together. `None` on
/// `SavedQuery.schedule` means on-demand execution only; every field here is
/// otherwise only ever read once that's `Some`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScheduleState {
    /// Whether the query has its default "keeps failing" alert rule. The
    /// rule itself lives on the Alerting page, where it can be tuned.
    pub alert_on_failure: bool,

    /// Consecutive scheduled-run failures, reset to 0 on a successful run.
    /// Lets the UI distinguish a single blip from a schedule that's been
    /// failing repeatedly.
    pub consecutive_failures: i32,

    /// Cron expression in the platform's shared dialect — the same grammar
    /// Pipelines accept (5 fields with ranges/steps/lists and `JAN`/`MON`
    /// names, or a `@daily`/`@every 1h` shorthand), validated by
    /// `hf_lib_domain_pipeline::models::validate_schedule`.
    ///
    /// Always evaluated in **UTC**, like every other cron on the platform
    /// (Pipeline CronJobs, Iceberg optimize, CNPG scheduled backups). There is
    /// deliberately no per-query timezone: adding one is a product decision
    /// that has to cover DST for all of them at once, not just this surface.
    pub cron: String,

    /// Why the last run failed. **Redacted to `None` for every reader except
    /// the query's owner** (see `SavedQuery::redact_for`): engine errors
    /// name catalogs, schemas, tables and columns, and any org member can read
    /// any saved query today, so a raw passthrough would route Trino's error
    /// text around the dock's OPA column policy.
    pub last_error: Option<String>,

    pub last_run_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_status: Option<ScheduledRunStatus>,

    /// When this schedule last completed successfully, distinct from
    /// `last_run_at` (which updates on every attempt, success or failure).
    /// `None` if it has never succeeded. Measures staleness in wall-clock
    /// time — `consecutive_failures` alone can't tell a 5-minute schedule
    /// apart from a daily one that's failed the same number of times.
    pub last_success_at: Option<chrono::DateTime<chrono::Utc>>,

    /// When the next run is due.
    ///
    /// `None` means "due at the next poll" — the scheduler's claim predicate is
    /// `(next_run_at IS NULL OR next_run_at <= now())`, so a freshly created or
    /// freshly re-scheduled query runs on the next tick rather than waiting for
    /// something to compute an occurrence first. It stays `None` until the
    /// first run: `scheduled_query_runner_job` is the only writer, advancing it
    /// via `next_occurrence` after each attempt. A UI must therefore read
    /// `None` as "imminent", never as "not scheduled".
    pub next_run_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The service account this schedule runs as. Its token is what reaches
    /// Trino, so this — not the query's `created_by` — is the identity OPA
    /// authorizes the run against (see ADR-0041).
    ///
    /// `None` only ever describes a schedule that cannot currently run: a
    /// pre-ADR-0041 row suspended by the migration and still awaiting an
    /// assignment, or one whose account was removed. The DB mirrors exactly
    /// that (`saved_queries_active_schedule_needs_service_account`), and
    /// `claim_due` skips such rows, so an active schedule always has one.
    pub service_account_id: Option<uuid::Uuid>,

    /// While `true`, the poller's `claim_due` never claims this row, even
    /// past its stored `next_run_at` — a schedule can be paused without
    /// losing its cron or its run history.
    pub suspended: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScheduleState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alert_on_failure: bool,
        consecutive_failures: i32,
        cron: impl Into<String>,
        suspended: bool,
    ) -> Self {
        Self {
            alert_on_failure,
            consecutive_failures,
            cron: cron.into(),
            last_error: None,
            last_run_at: None,
            last_status: None,
            last_success_at: None,
            next_run_at: None,
            service_account_id: None,
            suspended,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScheduleState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("alert_on_failure")?;
        let field_1 = fields.required("consecutive_failures")?;
        let field_2 = fields.required("cron")?;
        let field_3 = fields.optional("last_error")?;
        let field_4 = fields.optional("last_run_at")?;
        let field_5 = fields.optional("last_status")?;
        let field_6 = fields.optional("last_success_at")?;
        let field_7 = fields.optional("next_run_at")?;
        let field_8 = fields.optional("service_account_id")?;
        let field_9 = fields.required("suspended")?;
        let rest = fields.rest()?;
        Ok(Self {
            alert_on_failure: field_0,
            consecutive_failures: field_1,
            cron: field_2,
            last_error: field_3,
            last_run_at: field_4,
            last_status: field_5,
            last_success_at: field_6,
            next_run_at: field_7,
            service_account_id: field_8,
            suspended: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScheduleState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("alert_on_failure", &self.alert_on_failure)?;
        out.put("consecutive_failures", &self.consecutive_failures)?;
        out.put("cron", &self.cron)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        crate::models::codec::put_some(out, "last_run_at", &self.last_run_at)?;
        crate::models::codec::put_some(out, "last_status", &self.last_status)?;
        crate::models::codec::put_some(out, "last_success_at", &self.last_success_at)?;
        crate::models::codec::put_some(out, "next_run_at", &self.next_run_at)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        out.put("suspended", &self.suspended)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScheduleState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScheduleState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
