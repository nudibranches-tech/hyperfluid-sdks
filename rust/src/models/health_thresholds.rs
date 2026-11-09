// this file is @generated

/// What "too small", "too many deletes" and "too much history" currently mean
/// for this catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HealthThresholds {
    /// True when these came from the catalog's own maintenance schedule rather
    /// than from the defaults.
    pub from_schedule: bool,

    /// Derived from the schedule's `compact_files.file_size_threshold`, or the
    /// platform default when no schedule exists.
    pub small_file_threshold_bytes: i64,

    /// Derived from `expire_snapshots.retention_threshold`, in days.
    pub snapshot_retention_days: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HealthThresholds {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from_schedule: bool,
        small_file_threshold_bytes: i64,
        snapshot_retention_days: f64,
    ) -> Self {
        Self {
            from_schedule,
            small_file_threshold_bytes,
            snapshot_retention_days,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HealthThresholds {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from_schedule")?;
        let field_1 = fields.required("small_file_threshold_bytes")?;
        let field_2 = fields.required("snapshot_retention_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            from_schedule: field_0,
            small_file_threshold_bytes: field_1,
            snapshot_retention_days: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HealthThresholds {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from_schedule", &self.from_schedule)?;
        out.put(
            "small_file_threshold_bytes",
            &self.small_file_threshold_bytes,
        )?;
        out.put("snapshot_retention_days", &self.snapshot_retention_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HealthThresholds {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HealthThresholds {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
