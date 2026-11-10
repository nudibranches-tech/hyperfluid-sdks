// this file is @generated
use super::ref_status::RefStatus;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CountRefRequest {
    pub key: Option<Option<String>>,

    pub locked: Option<Option<bool>>,

    pub pipeline_id: Option<Option<uuid::Uuid>>,

    pub status: Option<Option<RefStatus>>,

    pub updated_at_after: Option<Option<chrono::DateTime<chrono::Utc>>>,

    pub updated_at_before: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CountRefRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            key: None,
            locked: None,
            pipeline_id: None,
            status: None,
            updated_at_after: None,
            updated_at_before: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `key`.
    #[must_use]
    pub fn key(mut self, key: impl Into<String>) -> Self {
        self.key = Some(Some(key.into()));
        self
    }

    /// Sends `key` as `null`, clearing it.
    #[must_use]
    pub fn clear_key(mut self) -> Self {
        self.key = Some(None);
        self
    }

    /// Sets `locked`.
    #[must_use]
    pub fn locked(mut self, locked: impl Into<bool>) -> Self {
        self.locked = Some(Some(locked.into()));
        self
    }

    /// Sends `locked` as `null`, clearing it.
    #[must_use]
    pub fn clear_locked(mut self) -> Self {
        self.locked = Some(None);
        self
    }

    /// Sets `pipeline_id`.
    #[must_use]
    pub fn pipeline_id(mut self, pipeline_id: impl Into<uuid::Uuid>) -> Self {
        self.pipeline_id = Some(Some(pipeline_id.into()));
        self
    }

    /// Sends `pipeline_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_pipeline_id(mut self) -> Self {
        self.pipeline_id = Some(None);
        self
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<RefStatus>) -> Self {
        self.status = Some(Some(status.into()));
        self
    }

    /// Sends `status` as `null`, clearing it.
    #[must_use]
    pub fn clear_status(mut self) -> Self {
        self.status = Some(None);
        self
    }

    /// Sets `updated_at_after`.
    #[must_use]
    pub fn updated_at_after(
        mut self,
        updated_at_after: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_after = Some(Some(updated_at_after.into()));
        self
    }

    /// Sends `updated_at_after` as `null`, clearing it.
    #[must_use]
    pub fn clear_updated_at_after(mut self) -> Self {
        self.updated_at_after = Some(None);
        self
    }

    /// Sets `updated_at_before`.
    #[must_use]
    pub fn updated_at_before(
        mut self,
        updated_at_before: impl Into<chrono::DateTime<chrono::Utc>>,
    ) -> Self {
        self.updated_at_before = Some(Some(updated_at_before.into()));
        self
    }

    /// Sends `updated_at_before` as `null`, clearing it.
    #[must_use]
    pub fn clear_updated_at_before(mut self) -> Self {
        self.updated_at_before = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CountRefRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("key")?;
        let field_1 = fields.nullable("locked")?;
        let field_2 = fields.nullable("pipeline_id")?;
        let field_3 = fields.nullable("status")?;
        let field_4 = fields.nullable("updated_at_after")?;
        let field_5 = fields.nullable("updated_at_before")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            locked: field_1,
            pipeline_id: field_2,
            status: field_3,
            updated_at_after: field_4,
            updated_at_before: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CountRefRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "key", &self.key)?;
        crate::models::codec::put_some(out, "locked", &self.locked)?;
        crate::models::codec::put_some(out, "pipeline_id", &self.pipeline_id)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "updated_at_after", &self.updated_at_after)?;
        crate::models::codec::put_some(out, "updated_at_before", &self.updated_at_before)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CountRefRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CountRefRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
