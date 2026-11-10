// this file is @generated

/// How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
/// advances one watermark for every tenant.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct AuditLogFreshness {
    /// Every decision ingested up to this instant has been rolled up into the durable log;
    /// `None` until the first rollup has run (or with no audit warehouse configured).
    pub complete_as_of: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogFreshness {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            complete_as_of: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogFreshness {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("complete_as_of")?;
        let rest = fields.rest()?;
        Ok(Self {
            complete_as_of: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogFreshness {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "complete_as_of", &self.complete_as_of)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogFreshness {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogFreshness {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
