// this file is @generated
use super::ref_status::RefStatus;

/// A reference to a file in a storage bucket
/// This reference is created upon scanning a bucket and is used to track the
/// status of the file through the pipeline.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Ref {
    pub attempts: i64,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub error_message: Option<String>,

    pub key: String,

    /// ARN-style metadata accumulated per step for this ref. Append-only.
    /// Format `hf:pipelines:{kind}[:{qualifier}]::{value}` — see
    /// `crate::models::labels` for builders. Used by retriable steps to skip
    /// already-completed work and by routing steps to record produced paths.
    pub labels: Option<Vec<String>>,

    pub locked_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The ID of the pipeline run that locked the reference
    /// This is used to track the progress of the pipeline run
    /// If the pipeline run is unhealthy (missed a heartbeat), the reference
    /// will be unlocked and the pipeline run will be considered failed.
    pub locked_by: Option<uuid::Uuid>,

    pub pipeline_checksum: String,

    pub pipeline_id: uuid::Uuid,

    pub status: RefStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Ref {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        key: impl Into<String>,
        pipeline_checksum: impl Into<String>,
        pipeline_id: uuid::Uuid,
        status: impl Into<RefStatus>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            attempts,
            created_at,
            error_message: None,
            key: key.into(),
            labels: None,
            locked_at: None,
            locked_by: None,
            pipeline_checksum: pipeline_checksum.into(),
            pipeline_id,
            status: status.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Ref {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attempts")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("error_message")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.optional("labels")?;
        let field_5 = fields.optional("locked_at")?;
        let field_6 = fields.optional("locked_by")?;
        let field_7 = fields.required("pipeline_checksum")?;
        let field_8 = fields.required("pipeline_id")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            attempts: field_0,
            created_at: field_1,
            error_message: field_2,
            key: field_3,
            labels: field_4,
            locked_at: field_5,
            locked_by: field_6,
            pipeline_checksum: field_7,
            pipeline_id: field_8,
            status: field_9,
            updated_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Ref {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attempts", &self.attempts)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error_message", &self.error_message)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "labels", &self.labels)?;
        crate::models::codec::put_some(out, "locked_at", &self.locked_at)?;
        crate::models::codec::put_some(out, "locked_by", &self.locked_by)?;
        out.put("pipeline_checksum", &self.pipeline_checksum)?;
        out.put("pipeline_id", &self.pipeline_id)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Ref {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Ref {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
