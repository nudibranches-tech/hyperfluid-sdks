// this file is @generated
use super::{
    code_owner_dto::CodeOwnerDto, code_permission_mode_dto::CodePermissionModeDto,
    code_repository_dto::CodeRepositoryDto, code_session_access_dto::CodeSessionAccessDto,
    code_session_activity_dto::CodeSessionActivityDto,
    code_session_environment_dto::CodeSessionEnvironmentDto,
    code_session_phase_dto::CodeSessionPhaseDto, code_session_purpose_dto::CodeSessionPurposeDto,
    code_setup_dto::CodeSetupDto, code_title_source_dto::CodeTitleSourceDto,
    code_unregistered_dto::CodeUnregisteredDto, code_visibility_dto::CodeVisibilityDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionResponse {
    pub access: CodeSessionAccessDto,

    pub activity: Option<CodeSessionActivityDto>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub environment: Option<CodeSessionEnvironmentDto>,

    /// When the organization's retention rule deletes the session if nothing
    /// happens in it; absent when sessions are kept.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The id of the session this one forks, while it is registered.
    pub forked_from: Option<uuid::Uuid>,

    /// The console id. For an `unregistered` session, the CR's uid: no
    /// per-session route takes it.
    pub id: uuid::Uuid,

    /// The caller owns the session.
    pub is_owner: bool,

    /// Last prompt, answer or resume; the creation time before any.
    pub last_activity_at: chrono::DateTime<chrono::Utc>,

    /// The CR name (`cs-…`).
    pub name: String,

    pub owner: CodeOwnerDto,

    pub permission_mode: CodePermissionModeDto,

    pub phase: CodeSessionPhaseDto,

    /// Sandbox profile name; absent = the built-in Default.
    pub profile: Option<String>,

    pub purpose: CodeSessionPurposeDto,

    /// In the order of the spec; the first is the primary one. Empty = a
    /// scratch sandbox.
    pub repositories: Vec<CodeRepositoryDto>,

    /// The session was put to sleep (an idle sleep is `phase` only).
    pub suspended: bool,

    /// Why it sleeps: `user`, `running_limit` (the owner started or woke
    /// another one past their running-session cap), `owner_removed`, or
    /// `idle` (its idle timer, `suspended` false).
    pub suspended_reason: Option<String>,

    /// The title, or the first line of the first prompt.
    pub title: String,

    pub title_source: CodeTitleSourceDto,

    pub unregistered: Option<CodeUnregisteredDto>,

    pub visibility: CodeVisibilityDto,

    /// Prompts that will never be delivered (out of attempts, or refused by
    /// a rule), kept until the queue's 72-hour sweep.
    pub failed_prompts: i64,

    /// Status detail from the operator (why a session failed…).
    pub message: Option<String>,

    /// Default model of the session, `<provider>/<model>`.
    pub model: Option<String>,

    /// Prompts waiting for the sandbox to be ready.
    pub queued_prompts: i64,

    /// A retry was requested and the operator has not acted on it yet (for at
    /// most two minutes): the phase still shows the failure.
    pub retry_pending: bool,

    pub setup: Option<CodeSetupDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access: CodeSessionAccessDto,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        is_owner: bool,
        last_activity_at: chrono::DateTime<chrono::Utc>,
        name: impl Into<String>,
        owner: CodeOwnerDto,
        permission_mode: impl Into<CodePermissionModeDto>,
        phase: impl Into<CodeSessionPhaseDto>,
        purpose: impl Into<CodeSessionPurposeDto>,
        repositories: Vec<CodeRepositoryDto>,
        suspended: bool,
        title: impl Into<String>,
        title_source: impl Into<CodeTitleSourceDto>,
        visibility: impl Into<CodeVisibilityDto>,
        failed_prompts: i64,
        queued_prompts: i64,
        retry_pending: bool,
    ) -> Self {
        Self {
            access,
            activity: None,
            created_at,
            environment: None,
            expires_at: None,
            forked_from: None,
            id,
            is_owner,
            last_activity_at,
            name: name.into(),
            owner,
            permission_mode: permission_mode.into(),
            phase: phase.into(),
            profile: None,
            purpose: purpose.into(),
            repositories,
            suspended,
            suspended_reason: None,
            title: title.into(),
            title_source: title_source.into(),
            unregistered: None,
            visibility: visibility.into(),
            failed_prompts,
            message: None,
            model: None,
            queued_prompts,
            retry_pending,
            setup: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access")?;
        let field_1 = fields.optional("activity")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("environment")?;
        let field_4 = fields.optional("expires_at")?;
        let field_5 = fields.optional("forked_from")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("is_owner")?;
        let field_8 = fields.required("last_activity_at")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.required("owner")?;
        let field_11 = fields.required("permission_mode")?;
        let field_12 = fields.required("phase")?;
        let field_13 = fields.optional("profile")?;
        let field_14 = fields.required("purpose")?;
        let field_15 = fields.required("repositories")?;
        let field_16 = fields.required("suspended")?;
        let field_17 = fields.optional("suspended_reason")?;
        let field_18 = fields.required("title")?;
        let field_19 = fields.required("title_source")?;
        let field_20 = fields.optional("unregistered")?;
        let field_21 = fields.required("visibility")?;
        let field_22 = fields.required("failed_prompts")?;
        let field_23 = fields.optional("message")?;
        let field_24 = fields.optional("model")?;
        let field_25 = fields.required("queued_prompts")?;
        let field_26 = fields.required("retry_pending")?;
        let field_27 = fields.optional("setup")?;
        let rest = fields.rest()?;
        Ok(Self {
            access: field_0,
            activity: field_1,
            created_at: field_2,
            environment: field_3,
            expires_at: field_4,
            forked_from: field_5,
            id: field_6,
            is_owner: field_7,
            last_activity_at: field_8,
            name: field_9,
            owner: field_10,
            permission_mode: field_11,
            phase: field_12,
            profile: field_13,
            purpose: field_14,
            repositories: field_15,
            suspended: field_16,
            suspended_reason: field_17,
            title: field_18,
            title_source: field_19,
            unregistered: field_20,
            visibility: field_21,
            failed_prompts: field_22,
            message: field_23,
            model: field_24,
            queued_prompts: field_25,
            retry_pending: field_26,
            setup: field_27,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access", &self.access)?;
        crate::models::codec::put_some(out, "activity", &self.activity)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "environment", &self.environment)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "forked_from", &self.forked_from)?;
        out.put("id", &self.id)?;
        out.put("is_owner", &self.is_owner)?;
        out.put("last_activity_at", &self.last_activity_at)?;
        out.put("name", &self.name)?;
        out.put("owner", &self.owner)?;
        out.put("permission_mode", &self.permission_mode)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "profile", &self.profile)?;
        out.put("purpose", &self.purpose)?;
        out.put("repositories", &self.repositories)?;
        out.put("suspended", &self.suspended)?;
        crate::models::codec::put_some(out, "suspended_reason", &self.suspended_reason)?;
        out.put("title", &self.title)?;
        out.put("title_source", &self.title_source)?;
        crate::models::codec::put_some(out, "unregistered", &self.unregistered)?;
        out.put("visibility", &self.visibility)?;
        out.put("failed_prompts", &self.failed_prompts)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("queued_prompts", &self.queued_prompts)?;
        out.put("retry_pending", &self.retry_pending)?;
        crate::models::codec::put_some(out, "setup", &self.setup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
