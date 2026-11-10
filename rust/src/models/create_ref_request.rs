// this file is @generated
use super::ref_status::RefStatus;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateRefRequest {
    pub key: String,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    pub status: Option<Option<RefStatus>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateRefRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
    ) -> Self {
        Self {
            key: key.into(),
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status: None,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for CreateRefRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("pipeline_checksum")?;
        let field_2 = fields.required("pipeline_id")?;
        let field_3 = fields.nullable("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            pipeline_checksum: field_1,
            pipeline_id: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateRefRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("pipeline_checksum", &self.pipeline_checksum)?;
        out.put("pipeline_id", &self.pipeline_id)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateRefRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateRefRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
