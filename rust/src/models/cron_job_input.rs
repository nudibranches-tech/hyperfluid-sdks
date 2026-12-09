// this file is @generated
use super::cron_concurrency_policy::CronConcurrencyPolicy;

/// Runs the app's container to completion on a schedule, instead of serving
/// traffic. Setting it makes the app a CronJob: it must listen on no port, not
/// be exposed to the internet, and have neither autoscaling, custom domains, a
/// health check nor metrics.
///
/// Every field but `schedule` is optional and, when left out, takes the platform
/// default at reconcile time (`Forbid`, 1 retry, no deadline, not suspended).
#[derive(Clone, Debug, PartialEq)]
pub struct CronJobInput {
    /// Seconds a run may last before it is stopped and counts as failed.
    pub active_deadline_seconds: Option<Option<i32>>,

    /// Times a failed run is retried before it counts as failed (at most 100).
    pub backoff_limit: Option<Option<i32>>,

    pub concurrency_policy: Option<Option<CronConcurrencyPolicy>>,

    /// Cron expression with five fields (minute hour day-of-month month
    /// day-of-week, numeric or `MON`/`JAN` names), or `@hourly`, `@daily`,
    /// `@weekly`, `@monthly`, `@yearly`, `@every <duration>`. Read in
    /// `time_zone`, UTC when that is absent.
    pub schedule: String,

    /// When true no new run starts; a run already going finishes. The app being
    /// stopped (`enabled: false`) suspends it too.
    pub suspend: Option<Option<bool>>,

    /// IANA time zone the schedule is read in (e.g. `Europe/Paris`).
    pub time_zone: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CronJobInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schedule: impl Into<String>) -> Self {
        Self {
            active_deadline_seconds: None,
            backoff_limit: None,
            concurrency_policy: None,
            schedule: schedule.into(),
            suspend: None,
            time_zone: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `active_deadline_seconds`.
    #[must_use]
    pub fn active_deadline_seconds(mut self, active_deadline_seconds: impl Into<i32>) -> Self {
        self.active_deadline_seconds = Some(Some(active_deadline_seconds.into()));
        self
    }

    /// Sends `active_deadline_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_active_deadline_seconds(mut self) -> Self {
        self.active_deadline_seconds = Some(None);
        self
    }

    /// Sets `backoff_limit`.
    #[must_use]
    pub fn backoff_limit(mut self, backoff_limit: impl Into<i32>) -> Self {
        self.backoff_limit = Some(Some(backoff_limit.into()));
        self
    }

    /// Sends `backoff_limit` as `null`, clearing it.
    #[must_use]
    pub fn clear_backoff_limit(mut self) -> Self {
        self.backoff_limit = Some(None);
        self
    }

    /// Sets `concurrency_policy`.
    #[must_use]
    pub fn concurrency_policy(
        mut self,
        concurrency_policy: impl Into<CronConcurrencyPolicy>,
    ) -> Self {
        self.concurrency_policy = Some(Some(concurrency_policy.into()));
        self
    }

    /// Sends `concurrency_policy` as `null`, clearing it.
    #[must_use]
    pub fn clear_concurrency_policy(mut self) -> Self {
        self.concurrency_policy = Some(None);
        self
    }

    /// Sets `suspend`.
    #[must_use]
    pub fn suspend(mut self, suspend: impl Into<bool>) -> Self {
        self.suspend = Some(Some(suspend.into()));
        self
    }

    /// Sends `suspend` as `null`, clearing it.
    #[must_use]
    pub fn clear_suspend(mut self) -> Self {
        self.suspend = Some(None);
        self
    }

    /// Sets `time_zone`.
    #[must_use]
    pub fn time_zone(mut self, time_zone: impl Into<String>) -> Self {
        self.time_zone = Some(Some(time_zone.into()));
        self
    }

    /// Sends `time_zone` as `null`, clearing it.
    #[must_use]
    pub fn clear_time_zone(mut self) -> Self {
        self.time_zone = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CronJobInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("active_deadline_seconds")?;
        let field_1 = fields.nullable("backoff_limit")?;
        let field_2 = fields.nullable("concurrency_policy")?;
        let field_3 = fields.required("schedule")?;
        let field_4 = fields.nullable("suspend")?;
        let field_5 = fields.nullable("time_zone")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_deadline_seconds: field_0,
            backoff_limit: field_1,
            concurrency_policy: field_2,
            schedule: field_3,
            suspend: field_4,
            time_zone: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CronJobInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "active_deadline_seconds",
            &self.active_deadline_seconds,
        )?;
        crate::models::codec::put_some(out, "backoff_limit", &self.backoff_limit)?;
        crate::models::codec::put_some(out, "concurrency_policy", &self.concurrency_policy)?;
        out.put("schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "suspend", &self.suspend)?;
        crate::models::codec::put_some(out, "time_zone", &self.time_zone)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CronJobInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CronJobInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
