// this file is @generated

/// Body to set an org's per-org logs retention (ADR-0020 query-time visibility
/// clamp). `null` clears the clamp (the org sees the full global window); a
/// value must be within `1..=30` days.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetOrganizationLogsRetentionRequestBody {
    pub logs_retention_days: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetOrganizationLogsRetentionRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            logs_retention_days: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `logs_retention_days`.
    #[must_use]
    pub fn logs_retention_days(mut self, logs_retention_days: impl Into<i32>) -> Self {
        self.logs_retention_days = Some(Some(logs_retention_days.into()));
        self
    }

    /// Sends `logs_retention_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_logs_retention_days(mut self) -> Self {
        self.logs_retention_days = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetOrganizationLogsRetentionRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("logs_retention_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            logs_retention_days: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetOrganizationLogsRetentionRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "logs_retention_days", &self.logs_retention_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetOrganizationLogsRetentionRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetOrganizationLogsRetentionRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
