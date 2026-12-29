// this file is @generated
use super::{llm_async_file_purpose::LlmAsyncFilePurpose, llm_async_file_state::LlmAsyncFileState};

/// A file of an organization: an uploaded batch input, or a batch's output or error file.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncFileView {
    pub api_key_id: uuid::Uuid,

    pub api_key_name: Option<String>,

    /// Plaintext size; zero while the file is uploading.
    pub bytes: i64,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    /// Empty when `filename_sealed`.
    pub filename: String,

    /// The name is sealed (a file that requires `hds`): only the gateway can open it, so `filename`
    /// is empty and the console shows it as protected.
    pub filename_sealed: Option<bool>,

    pub id: uuid::Uuid,

    /// Output and error files: the batch that wrote them.
    pub job_id: Option<uuid::Uuid>,

    pub line_count: Option<i32>,

    pub organization_id: uuid::Uuid,

    /// The id the public API shows: `file-<hex>`.
    pub public_id: String,

    pub purged_at: Option<chrono::DateTime<chrono::Utc>>,

    pub purpose: LlmAsyncFilePurpose,

    pub site: String,

    pub state: LlmAsyncFileState,

    pub uploaded_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncFileView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_key_id: uuid::Uuid,
        bytes: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        expires_at: chrono::DateTime<chrono::Utc>,
        filename: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        public_id: impl Into<String>,
        purpose: impl Into<LlmAsyncFilePurpose>,
        site: impl Into<String>,
        state: impl Into<LlmAsyncFileState>,
    ) -> Self {
        Self {
            api_key_id,
            api_key_name: None,
            bytes,
            created_at,
            deleted_at: None,
            expires_at,
            filename: filename.into(),
            filename_sealed: None,
            id,
            job_id: None,
            line_count: None,
            organization_id,
            public_id: public_id.into(),
            purged_at: None,
            purpose: purpose.into(),
            site: site.into(),
            state: state.into(),
            uploaded_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncFileView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_key_id")?;
        let field_1 = fields.optional("api_key_name")?;
        let field_2 = fields.required("bytes")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("deleted_at")?;
        let field_5 = fields.required("expires_at")?;
        let field_6 = fields.required("filename")?;
        let field_7 = fields.optional("filename_sealed")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.optional("job_id")?;
        let field_10 = fields.optional("line_count")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.required("public_id")?;
        let field_13 = fields.optional("purged_at")?;
        let field_14 = fields.required("purpose")?;
        let field_15 = fields.required("site")?;
        let field_16 = fields.required("state")?;
        let field_17 = fields.optional("uploaded_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            api_key_name: field_1,
            bytes: field_2,
            created_at: field_3,
            deleted_at: field_4,
            expires_at: field_5,
            filename: field_6,
            filename_sealed: field_7,
            id: field_8,
            job_id: field_9,
            line_count: field_10,
            organization_id: field_11,
            public_id: field_12,
            purged_at: field_13,
            purpose: field_14,
            site: field_15,
            state: field_16,
            uploaded_at: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncFileView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_key_id", &self.api_key_id)?;
        crate::models::codec::put_some(out, "api_key_name", &self.api_key_name)?;
        out.put("bytes", &self.bytes)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deleted_at", &self.deleted_at)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("filename", &self.filename)?;
        crate::models::codec::put_some(out, "filename_sealed", &self.filename_sealed)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "job_id", &self.job_id)?;
        crate::models::codec::put_some(out, "line_count", &self.line_count)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("public_id", &self.public_id)?;
        crate::models::codec::put_some(out, "purged_at", &self.purged_at)?;
        out.put("purpose", &self.purpose)?;
        out.put("site", &self.site)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "uploaded_at", &self.uploaded_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncFileView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncFileView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
