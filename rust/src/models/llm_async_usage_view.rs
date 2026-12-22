// this file is @generated
use super::llm_async_limits::LlmAsyncLimits;

/// What an organization holds in the plane, against its limits.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncUsageView {
    /// Jobs in a non-terminal state.
    pub active_jobs: i64,

    pub limits: LlmAsyncLimits,

    /// Items `pending` or `running`.
    pub queued_items: i64,

    pub queued_items_limit: i64,

    /// The retention rule's built-in value in hours (the organization's own rule applies to
    /// jobs finishing after it changed).
    pub retention_hours_default: i32,

    /// Ciphertext and reserved bytes of its files and jobs not yet purged.
    pub stored_bytes: i64,

    pub stored_bytes_limit: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncUsageView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active_jobs: i64,
        limits: LlmAsyncLimits,
        queued_items: i64,
        queued_items_limit: i64,
        retention_hours_default: i32,
        stored_bytes: i64,
        stored_bytes_limit: i64,
    ) -> Self {
        Self {
            active_jobs,
            limits,
            queued_items,
            queued_items_limit,
            retention_hours_default,
            stored_bytes,
            stored_bytes_limit,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncUsageView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active_jobs")?;
        let field_1 = fields.required("limits")?;
        let field_2 = fields.required("queued_items")?;
        let field_3 = fields.required("queued_items_limit")?;
        let field_4 = fields.required("retention_hours_default")?;
        let field_5 = fields.required("stored_bytes")?;
        let field_6 = fields.required("stored_bytes_limit")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_jobs: field_0,
            limits: field_1,
            queued_items: field_2,
            queued_items_limit: field_3,
            retention_hours_default: field_4,
            stored_bytes: field_5,
            stored_bytes_limit: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncUsageView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active_jobs", &self.active_jobs)?;
        out.put("limits", &self.limits)?;
        out.put("queued_items", &self.queued_items)?;
        out.put("queued_items_limit", &self.queued_items_limit)?;
        out.put("retention_hours_default", &self.retention_hours_default)?;
        out.put("stored_bytes", &self.stored_bytes)?;
        out.put("stored_bytes_limit", &self.stored_bytes_limit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncUsageView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncUsageView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
