// this file is @generated
use super::list_audit_log_item::ListAuditLogItem;

/// The live tail: raw, per-decision rows not yet compacted into the durable log.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LiveAuditLog {
    /// The durable log's watermark; rows start one rollup overlap before it, so the newest few
    /// minutes of the durable log also appear here. `None` when no rollup has run yet, in which
    /// case the tail is bounded to the last hour instead.
    pub complete_as_of: Option<chrono::DateTime<chrono::Utc>>,

    /// Newest first, capped by the request `limit`.
    pub data: Vec<ListAuditLogItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LiveAuditLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<ListAuditLogItem>) -> Self {
        Self {
            complete_as_of: None,
            data,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LiveAuditLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("complete_as_of")?;
        let field_1 = fields.required("data")?;
        let rest = fields.rest()?;
        Ok(Self {
            complete_as_of: field_0,
            data: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LiveAuditLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "complete_as_of", &self.complete_as_of)?;
        out.put("data", &self.data)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LiveAuditLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LiveAuditLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
