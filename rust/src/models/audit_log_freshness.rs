// this file is @generated

/// How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
/// advances one watermark for every tenant.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogFreshness {
    /// `false` when this platform has no audit warehouse: every audit read is then empty because
    /// nothing is recorded, not because nothing happened.
    pub collection_enabled: bool,

    /// Every decision ingested up to this instant has been rolled up into the durable log;
    /// absent until the first rollup has run (or with no audit warehouse configured).
    pub complete_as_of: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogFreshness {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(collection_enabled: bool) -> Self {
        Self {
            collection_enabled,
            complete_as_of: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogFreshness {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("collection_enabled")?;
        let field_1 = fields.optional("complete_as_of")?;
        let rest = fields.rest()?;
        Ok(Self {
            collection_enabled: field_0,
            complete_as_of: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogFreshness {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("collection_enabled", &self.collection_enabled)?;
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
