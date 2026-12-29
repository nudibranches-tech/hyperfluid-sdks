// this file is @generated
use super::{
    llm_async_job_kind::LlmAsyncJobKind, llm_async_job_state::LlmAsyncJobState,
    llm_async_run_window::LlmAsyncRunWindow, validation_error::ValidationError,
};

/// A batch or an async request of an organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncJobView {
    pub api_key_id: uuid::Uuid,

    /// The key's name; absent once the key is deleted.
    pub api_key_name: Option<String>,

    pub cancel_requested_at: Option<chrono::DateTime<chrono::Utc>>,

    pub cancelled_items: i32,

    pub completed_items: i32,

    pub completion_window_secs: i32,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_tags: Vec<String>,

    /// Registry path without the leading slash, for example `v1/chat/completions`.
    pub endpoint: String,

    /// Job-level failure code (`invalid_batch_file`, `validation_failed`, ...).
    pub error_code: Option<String>,

    pub error_file_id: Option<uuid::Uuid>,

    pub expired_items: i32,

    pub expires_at: chrono::DateTime<chrono::Utc>,

    pub failed_items: i32,

    pub finalizing_at: Option<chrono::DateTime<chrono::Utc>>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub in_progress_at: Option<chrono::DateTime<chrono::Utc>>,

    pub input_file_id: Option<uuid::Uuid>,

    pub input_tokens: i64,

    pub kind: LlmAsyncJobKind,

    /// The batch's `metadata`: at most 16 string pairs.
    pub metadata: Option<std::collections::HashMap<String, serde_json::Value>>,

    /// The metadata is sealed (a job that requires `hds`): only the gateway can open it, so
    /// `metadata` is absent and the console shows it as protected.
    pub metadata_sealed: Option<bool>,

    pub organization_id: uuid::Uuid,

    pub output_file_id: Option<uuid::Uuid>,

    pub output_tokens: i64,

    /// The id the public API shows: `batch_<hex>` or `async_<hex>`.
    pub public_id: String,

    /// When the content is deleted from the payload store.
    pub purge_after: Option<chrono::DateTime<chrono::Utc>>,

    /// Set once the content is gone; the row stays as metadata until the retention ends.
    pub purged_at: Option<chrono::DateTime<chrono::Utc>>,

    pub required_certifications: Vec<String>,

    pub run_window: LlmAsyncRunWindow,

    pub site: String,

    pub state: LlmAsyncJobState,

    pub terminal_state: Option<LlmAsyncJobState>,

    pub total_items: i32,

    /// When a batch passed validation and was queued. Absent for an async request (never
    /// validated), a batch still validating or rejected, and batches validated before the
    /// console recorded it.
    pub validated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// At most 100 file-level or line-level errors of a rejected batch; `line` is 0-based.
    pub validation_errors: Vec<ValidationError>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncJobView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_key_id: uuid::Uuid,
        cancelled_items: i32,
        completed_items: i32,
        completion_window_secs: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        data_tags: Vec<String>,
        endpoint: impl Into<String>,
        expired_items: i32,
        expires_at: chrono::DateTime<chrono::Utc>,
        failed_items: i32,
        id: uuid::Uuid,
        input_tokens: i64,
        kind: impl Into<LlmAsyncJobKind>,
        organization_id: uuid::Uuid,
        output_tokens: i64,
        public_id: impl Into<String>,
        required_certifications: Vec<String>,
        run_window: impl Into<LlmAsyncRunWindow>,
        site: impl Into<String>,
        state: impl Into<LlmAsyncJobState>,
        total_items: i32,
        validation_errors: Vec<ValidationError>,
    ) -> Self {
        Self {
            api_key_id,
            api_key_name: None,
            cancel_requested_at: None,
            cancelled_items,
            completed_items,
            completion_window_secs,
            created_at,
            data_tags,
            endpoint: endpoint.into(),
            error_code: None,
            error_file_id: None,
            expired_items,
            expires_at,
            failed_items,
            finalizing_at: None,
            finished_at: None,
            id,
            in_progress_at: None,
            input_file_id: None,
            input_tokens,
            kind: kind.into(),
            metadata: None,
            metadata_sealed: None,
            organization_id,
            output_file_id: None,
            output_tokens,
            public_id: public_id.into(),
            purge_after: None,
            purged_at: None,
            required_certifications,
            run_window: run_window.into(),
            site: site.into(),
            state: state.into(),
            terminal_state: None,
            total_items,
            validated_at: None,
            validation_errors,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncJobView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_key_id")?;
        let field_1 = fields.optional("api_key_name")?;
        let field_2 = fields.optional("cancel_requested_at")?;
        let field_3 = fields.required("cancelled_items")?;
        let field_4 = fields.required("completed_items")?;
        let field_5 = fields.required("completion_window_secs")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.required("data_tags")?;
        let field_8 = fields.required("endpoint")?;
        let field_9 = fields.optional("error_code")?;
        let field_10 = fields.optional("error_file_id")?;
        let field_11 = fields.required("expired_items")?;
        let field_12 = fields.required("expires_at")?;
        let field_13 = fields.required("failed_items")?;
        let field_14 = fields.optional("finalizing_at")?;
        let field_15 = fields.optional("finished_at")?;
        let field_16 = fields.required("id")?;
        let field_17 = fields.optional("in_progress_at")?;
        let field_18 = fields.optional("input_file_id")?;
        let field_19 = fields.required("input_tokens")?;
        let field_20 = fields.required("kind")?;
        let field_21 = fields.optional("metadata")?;
        let field_22 = fields.optional("metadata_sealed")?;
        let field_23 = fields.required("organization_id")?;
        let field_24 = fields.optional("output_file_id")?;
        let field_25 = fields.required("output_tokens")?;
        let field_26 = fields.required("public_id")?;
        let field_27 = fields.optional("purge_after")?;
        let field_28 = fields.optional("purged_at")?;
        let field_29 = fields.required("required_certifications")?;
        let field_30 = fields.required("run_window")?;
        let field_31 = fields.required("site")?;
        let field_32 = fields.required("state")?;
        let field_33 = fields.optional("terminal_state")?;
        let field_34 = fields.required("total_items")?;
        let field_35 = fields.optional("validated_at")?;
        let field_36 = fields.required("validation_errors")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_id: field_0,
            api_key_name: field_1,
            cancel_requested_at: field_2,
            cancelled_items: field_3,
            completed_items: field_4,
            completion_window_secs: field_5,
            created_at: field_6,
            data_tags: field_7,
            endpoint: field_8,
            error_code: field_9,
            error_file_id: field_10,
            expired_items: field_11,
            expires_at: field_12,
            failed_items: field_13,
            finalizing_at: field_14,
            finished_at: field_15,
            id: field_16,
            in_progress_at: field_17,
            input_file_id: field_18,
            input_tokens: field_19,
            kind: field_20,
            metadata: field_21,
            metadata_sealed: field_22,
            organization_id: field_23,
            output_file_id: field_24,
            output_tokens: field_25,
            public_id: field_26,
            purge_after: field_27,
            purged_at: field_28,
            required_certifications: field_29,
            run_window: field_30,
            site: field_31,
            state: field_32,
            terminal_state: field_33,
            total_items: field_34,
            validated_at: field_35,
            validation_errors: field_36,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncJobView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_key_id", &self.api_key_id)?;
        crate::models::codec::put_some(out, "api_key_name", &self.api_key_name)?;
        crate::models::codec::put_some(out, "cancel_requested_at", &self.cancel_requested_at)?;
        out.put("cancelled_items", &self.cancelled_items)?;
        out.put("completed_items", &self.completed_items)?;
        out.put("completion_window_secs", &self.completion_window_secs)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_tags", &self.data_tags)?;
        out.put("endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        crate::models::codec::put_some(out, "error_file_id", &self.error_file_id)?;
        out.put("expired_items", &self.expired_items)?;
        out.put("expires_at", &self.expires_at)?;
        out.put("failed_items", &self.failed_items)?;
        crate::models::codec::put_some(out, "finalizing_at", &self.finalizing_at)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "in_progress_at", &self.in_progress_at)?;
        crate::models::codec::put_some(out, "input_file_id", &self.input_file_id)?;
        out.put("input_tokens", &self.input_tokens)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "metadata", &self.metadata)?;
        crate::models::codec::put_some(out, "metadata_sealed", &self.metadata_sealed)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "output_file_id", &self.output_file_id)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("public_id", &self.public_id)?;
        crate::models::codec::put_some(out, "purge_after", &self.purge_after)?;
        crate::models::codec::put_some(out, "purged_at", &self.purged_at)?;
        out.put("required_certifications", &self.required_certifications)?;
        out.put("run_window", &self.run_window)?;
        out.put("site", &self.site)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "terminal_state", &self.terminal_state)?;
        out.put("total_items", &self.total_items)?;
        crate::models::codec::put_some(out, "validated_at", &self.validated_at)?;
        out.put("validation_errors", &self.validation_errors)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncJobView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncJobView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
