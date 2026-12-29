// this file is @generated

/// GC schedule and last-run status for a harbor's registry.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GcStatusResponse {
    /// Result of the most-recent GC job: `"WaitingForBackup"`,
    /// `"WaitingForReadOnly"`, `"Running"`, `"Succeeded"`, or `"Failed"`. `null` until the first GC run is recorded.
    pub last_gc_result: Option<String>,

    /// RFC3339 timestamp of the most-recent GC job's completion (or creation
    /// time if still running). `null` until the first GC run completes.
    pub last_gc_time: Option<String>,

    /// Active cron schedule (5-field). Falls back to `"0 3 * * *"` when not
    /// set on the spec — matches the platform default.
    pub schedule: String,

    /// Whether the daily GC CronJob is suspended. `false` when not set on the spec.
    pub suspended: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GcStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(schedule: impl Into<String>, suspended: bool) -> Self {
        Self {
            last_gc_result: None,
            last_gc_time: None,
            schedule: schedule.into(),
            suspended,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GcStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("last_gc_result")?;
        let field_1 = fields.optional("last_gc_time")?;
        let field_2 = fields.required("schedule")?;
        let field_3 = fields.required("suspended")?;
        let rest = fields.rest()?;
        Ok(Self {
            last_gc_result: field_0,
            last_gc_time: field_1,
            schedule: field_2,
            suspended: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GcStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "last_gc_result", &self.last_gc_result)?;
        crate::models::codec::put_some(out, "last_gc_time", &self.last_gc_time)?;
        out.put("schedule", &self.schedule)?;
        out.put("suspended", &self.suspended)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GcStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GcStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
