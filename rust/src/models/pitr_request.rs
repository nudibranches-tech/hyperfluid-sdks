// this file is @generated

/// Opt in to point-in-time recovery, and choose how tight it is.
#[derive(Clone, Debug, PartialEq)]
pub struct PitrRequest {
    /// Seconds between forced WAL segment switches. Absent takes the platform's recommended
    /// interval.
    pub archive_interval_seconds: Option<Option<i32>>,

    /// Keep a bounded recovery point objective.
    pub enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PitrRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool) -> Self {
        Self {
            archive_interval_seconds: None,
            enabled,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `archive_interval_seconds`.
    #[must_use]
    pub fn archive_interval_seconds(mut self, archive_interval_seconds: impl Into<i32>) -> Self {
        self.archive_interval_seconds = Some(Some(archive_interval_seconds.into()));
        self
    }

    /// Sends `archive_interval_seconds` as `null`, clearing it.
    #[must_use]
    pub fn clear_archive_interval_seconds(mut self) -> Self {
        self.archive_interval_seconds = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PitrRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("archive_interval_seconds")?;
        let field_1 = fields.required("enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            archive_interval_seconds: field_0,
            enabled: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PitrRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "archive_interval_seconds",
            &self.archive_interval_seconds,
        )?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PitrRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PitrRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
