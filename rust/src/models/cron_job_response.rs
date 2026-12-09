// this file is @generated
use super::cron_concurrency_policy::CronConcurrencyPolicy;

/// The schedule of a CronJob app, as declared, with what the CronJob reports.
/// An absent tunable means the platform default applies.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CronJobResponse {
    pub active_deadline_seconds: Option<i32>,

    /// Runs going right now. Absent until the operator has read the CronJob.
    pub active_jobs: Option<i32>,

    pub backoff_limit: Option<i32>,

    pub concurrency_policy: Option<CronConcurrencyPolicy>,

    /// RFC 3339 time the CronJob last started a run. Absent before the first run.
    pub last_schedule_time: Option<String>,

    /// RFC 3339 time a run last completed successfully. Absent until one has.
    pub last_successful_time: Option<String>,

    pub schedule: String,

    pub suspend: Option<bool>,

    pub time_zone: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CronJobResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schedule: impl Into<String>) -> Self {
        Self {
            active_deadline_seconds: None,
            active_jobs: None,
            backoff_limit: None,
            concurrency_policy: None,
            last_schedule_time: None,
            last_successful_time: None,
            schedule: schedule.into(),
            suspend: None,
            time_zone: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CronJobResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("active_deadline_seconds")?;
        let field_1 = fields.optional("active_jobs")?;
        let field_2 = fields.optional("backoff_limit")?;
        let field_3 = fields.optional("concurrency_policy")?;
        let field_4 = fields.optional("last_schedule_time")?;
        let field_5 = fields.optional("last_successful_time")?;
        let field_6 = fields.required("schedule")?;
        let field_7 = fields.optional("suspend")?;
        let field_8 = fields.optional("time_zone")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_deadline_seconds: field_0,
            active_jobs: field_1,
            backoff_limit: field_2,
            concurrency_policy: field_3,
            last_schedule_time: field_4,
            last_successful_time: field_5,
            schedule: field_6,
            suspend: field_7,
            time_zone: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CronJobResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "active_deadline_seconds",
            &self.active_deadline_seconds,
        )?;
        crate::models::codec::put_some(out, "active_jobs", &self.active_jobs)?;
        crate::models::codec::put_some(out, "backoff_limit", &self.backoff_limit)?;
        crate::models::codec::put_some(out, "concurrency_policy", &self.concurrency_policy)?;
        crate::models::codec::put_some(out, "last_schedule_time", &self.last_schedule_time)?;
        crate::models::codec::put_some(out, "last_successful_time", &self.last_successful_time)?;
        out.put("schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "suspend", &self.suspend)?;
        crate::models::codec::put_some(out, "time_zone", &self.time_zone)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CronJobResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CronJobResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
