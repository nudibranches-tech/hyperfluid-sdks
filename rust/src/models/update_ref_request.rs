// this file is @generated
use super::ref_status::RefStatus;

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateRefRequest {
    pub attempts: i64,

    pub error_message: Option<Option<String>>,

    pub key: String,

    pub labels: Option<Vec<String>>,

    pub locked_at: Option<Option<chrono::DateTime<chrono::Utc>>>,

    /// Lock-ownership guard: when set, the update only applies if the ref is
    /// still locked by this run. Protects against a run whose refs were
    /// reclaimed (dangling-lock janitor) clobbering the state written by the
    /// run that re-claimed them. When `None` the update is unconditional
    /// (console/manual actions).
    pub locked_by: Option<Option<uuid::Uuid>>,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    pub status: RefStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateRefRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i64,
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
        status: impl Into<RefStatus>,
    ) -> Self {
        Self {
            attempts,
            error_message: None,
            key: key.into(),
            labels: None,
            locked_at: None,
            locked_by: None,
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `error_message`.
    #[must_use]
    pub fn error_message(mut self, error_message: impl Into<String>) -> Self {
        self.error_message = Some(Some(error_message.into()));
        self
    }

    /// Sends `error_message` as `null`, clearing it.
    #[must_use]
    pub fn clear_error_message(mut self) -> Self {
        self.error_message = Some(None);
        self
    }

    /// Sets `labels`.
    #[must_use]
    pub fn labels(mut self, labels: impl Into<Vec<String>>) -> Self {
        self.labels = Some(labels.into());
        self
    }

    /// Sets `locked_at`.
    #[must_use]
    pub fn locked_at(mut self, locked_at: impl Into<chrono::DateTime<chrono::Utc>>) -> Self {
        self.locked_at = Some(Some(locked_at.into()));
        self
    }

    /// Sends `locked_at` as `null`, clearing it.
    #[must_use]
    pub fn clear_locked_at(mut self) -> Self {
        self.locked_at = Some(None);
        self
    }

    /// Sets `locked_by`.
    #[must_use]
    pub fn locked_by(mut self, locked_by: impl Into<uuid::Uuid>) -> Self {
        self.locked_by = Some(Some(locked_by.into()));
        self
    }

    /// Sends `locked_by` as `null`, clearing it.
    #[must_use]
    pub fn clear_locked_by(mut self) -> Self {
        self.locked_by = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateRefRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attempts")?;
        let field_1 = fields.nullable("error_message")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.optional("labels")?;
        let field_4 = fields.nullable("locked_at")?;
        let field_5 = fields.nullable("locked_by")?;
        let field_6 = fields.required("pipeline_checksum")?;
        let field_7 = fields.required("pipeline_id")?;
        let field_8 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            attempts: field_0,
            error_message: field_1,
            key: field_2,
            labels: field_3,
            locked_at: field_4,
            locked_by: field_5,
            pipeline_checksum: field_6,
            pipeline_id: field_7,
            status: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateRefRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attempts", &self.attempts)?;
        crate::models::codec::put_some(out, "error_message", &self.error_message)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "labels", &self.labels)?;
        crate::models::codec::put_some(out, "locked_at", &self.locked_at)?;
        crate::models::codec::put_some(out, "locked_by", &self.locked_by)?;
        out.put("pipeline_checksum", &self.pipeline_checksum)?;
        out.put("pipeline_id", &self.pipeline_id)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateRefRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateRefRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
