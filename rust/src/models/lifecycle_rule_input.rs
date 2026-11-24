// this file is @generated
use super::{
    abort_incomplete_multipart_upload_input::AbortIncompleteMultipartUploadInput,
    lifecycle_expiration_input::LifecycleExpirationInput,
    lifecycle_filter_input::LifecycleFilterInput,
    lifecycle_rule_status_input::LifecycleRuleStatusInput,
    lifecycle_transition_input::LifecycleTransitionInput,
    noncurrent_version_expiration_input::NoncurrentVersionExpirationInput,
    noncurrent_version_transition_input::NoncurrentVersionTransitionInput,
};

/// One lifecycle rule. Without an `id`, the console gives it one that
/// depends only on the rule.
#[derive(Clone, Debug, PartialEq)]
pub struct LifecycleRuleInput {
    pub abort_incomplete_multipart_upload: Option<AbortIncompleteMultipartUploadInput>,

    pub expiration: Option<LifecycleExpirationInput>,

    pub filter: Option<LifecycleFilterInput>,

    pub id: Option<String>,

    pub noncurrent_version_expiration: Option<NoncurrentVersionExpirationInput>,

    pub noncurrent_version_transitions: Option<Vec<NoncurrentVersionTransitionInput>>,

    pub status: LifecycleRuleStatusInput,

    pub transitions: Option<Vec<LifecycleTransitionInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LifecycleRuleInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<LifecycleRuleStatusInput>) -> Self {
        Self {
            abort_incomplete_multipart_upload: None,
            expiration: None,
            filter: None,
            id: None,
            noncurrent_version_expiration: None,
            noncurrent_version_transitions: None,
            status: status.into(),
            transitions: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `abort_incomplete_multipart_upload`.
    #[must_use]
    pub fn abort_incomplete_multipart_upload(
        mut self,
        abort_incomplete_multipart_upload: impl Into<AbortIncompleteMultipartUploadInput>,
    ) -> Self {
        self.abort_incomplete_multipart_upload = Some(abort_incomplete_multipart_upload.into());
        self
    }

    /// Sets `expiration`.
    #[must_use]
    pub fn expiration(mut self, expiration: impl Into<LifecycleExpirationInput>) -> Self {
        self.expiration = Some(expiration.into());
        self
    }

    /// Sets `filter`.
    #[must_use]
    pub fn filter(mut self, filter: impl Into<LifecycleFilterInput>) -> Self {
        self.filter = Some(filter.into());
        self
    }

    /// Sets `id`.
    #[must_use]
    pub fn id(mut self, id: impl Into<String>) -> Self {
        self.id = Some(id.into());
        self
    }

    /// Sets `noncurrent_version_expiration`.
    #[must_use]
    pub fn noncurrent_version_expiration(
        mut self,
        noncurrent_version_expiration: impl Into<NoncurrentVersionExpirationInput>,
    ) -> Self {
        self.noncurrent_version_expiration = Some(noncurrent_version_expiration.into());
        self
    }

    /// Sets `noncurrent_version_transitions`.
    #[must_use]
    pub fn noncurrent_version_transitions(
        mut self,
        noncurrent_version_transitions: impl Into<Vec<NoncurrentVersionTransitionInput>>,
    ) -> Self {
        self.noncurrent_version_transitions = Some(noncurrent_version_transitions.into());
        self
    }

    /// Sets `transitions`.
    #[must_use]
    pub fn transitions(mut self, transitions: impl Into<Vec<LifecycleTransitionInput>>) -> Self {
        self.transitions = Some(transitions.into());
        self
    }
}

impl crate::models::codec::Decode for LifecycleRuleInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("abort_incomplete_multipart_upload")?;
        let field_1 = fields.optional("expiration")?;
        let field_2 = fields.optional("filter")?;
        let field_3 = fields.optional("id")?;
        let field_4 = fields.optional("noncurrent_version_expiration")?;
        let field_5 = fields.optional("noncurrent_version_transitions")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.optional("transitions")?;
        let rest = fields.rest()?;
        Ok(Self {
            abort_incomplete_multipart_upload: field_0,
            expiration: field_1,
            filter: field_2,
            id: field_3,
            noncurrent_version_expiration: field_4,
            noncurrent_version_transitions: field_5,
            status: field_6,
            transitions: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LifecycleRuleInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "abort_incomplete_multipart_upload",
            &self.abort_incomplete_multipart_upload,
        )?;
        crate::models::codec::put_some(out, "expiration", &self.expiration)?;
        crate::models::codec::put_some(out, "filter", &self.filter)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        crate::models::codec::put_some(
            out,
            "noncurrent_version_expiration",
            &self.noncurrent_version_expiration,
        )?;
        crate::models::codec::put_some(
            out,
            "noncurrent_version_transitions",
            &self.noncurrent_version_transitions,
        )?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "transitions", &self.transitions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LifecycleRuleInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LifecycleRuleInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
