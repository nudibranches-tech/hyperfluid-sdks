// this file is @generated
use super::{
    code_handoff_input::CodeHandoffInput, code_permission_mode_dto::CodePermissionModeDto,
    code_repository_input::CodeRepositoryInput, code_visibility_dto::CodeVisibilityDto,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CreateCodeSessionRequest {
    /// opencode agent (`build`, `plan`…).
    pub agent: Option<Option<String>>,

    /// One of the model's `efforts`.
    pub effort: Option<Option<String>>,

    pub handoff: Option<Option<CodeHandoffInput>>,

    /// `<provider>/<model>` from the models list.
    pub model: Option<Option<String>>,

    pub permission_mode: Option<Option<CodePermissionModeDto>>,

    /// Sandbox profile name; absent = the built-in Default.
    pub profile: Option<Option<String>>,

    /// The first prompt; it also names the session and its working branch.
    /// Empty with `handoff`, which brings its own, or with `prompt_follows`.
    pub prompt: Option<String>,

    /// The first prompt carries files, which can only be uploaded to a session
    /// that exists: `prompt` still names the session, but is not queued or
    /// recorded here, and the caller sends it (with the files' references) to
    /// the new session once they are uploaded.
    pub prompt_follows: Option<bool>,

    /// At most 10, on any hosts; empty = a scratch sandbox with an empty
    /// workspace. The first is the primary one.
    pub repositories: Option<Vec<CodeRepositoryInput>>,

    pub visibility: Option<Option<CodeVisibilityDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateCodeSessionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            agent: None,
            effort: None,
            handoff: None,
            model: None,
            permission_mode: None,
            profile: None,
            prompt: None,
            prompt_follows: None,
            repositories: None,
            visibility: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `agent`.
    #[must_use]
    pub fn agent(mut self, agent: impl Into<String>) -> Self {
        self.agent = Some(Some(agent.into()));
        self
    }

    /// Sends `agent` as `null`, clearing it.
    #[must_use]
    pub fn clear_agent(mut self) -> Self {
        self.agent = Some(None);
        self
    }

    /// Sets `effort`.
    #[must_use]
    pub fn effort(mut self, effort: impl Into<String>) -> Self {
        self.effort = Some(Some(effort.into()));
        self
    }

    /// Sends `effort` as `null`, clearing it.
    #[must_use]
    pub fn clear_effort(mut self) -> Self {
        self.effort = Some(None);
        self
    }

    /// Sets `handoff`.
    #[must_use]
    pub fn handoff(mut self, handoff: impl Into<CodeHandoffInput>) -> Self {
        self.handoff = Some(Some(handoff.into()));
        self
    }

    /// Sends `handoff` as `null`, clearing it.
    #[must_use]
    pub fn clear_handoff(mut self) -> Self {
        self.handoff = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }

    /// Sets `permission_mode`.
    #[must_use]
    pub fn permission_mode(mut self, permission_mode: impl Into<CodePermissionModeDto>) -> Self {
        self.permission_mode = Some(Some(permission_mode.into()));
        self
    }

    /// Sends `permission_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_permission_mode(mut self) -> Self {
        self.permission_mode = Some(None);
        self
    }

    /// Sets `profile`.
    #[must_use]
    pub fn profile(mut self, profile: impl Into<String>) -> Self {
        self.profile = Some(Some(profile.into()));
        self
    }

    /// Sends `profile` as `null`, clearing it.
    #[must_use]
    pub fn clear_profile(mut self) -> Self {
        self.profile = Some(None);
        self
    }

    /// Sets `prompt`.
    #[must_use]
    pub fn prompt(mut self, prompt: impl Into<String>) -> Self {
        self.prompt = Some(prompt.into());
        self
    }

    /// Sets `prompt_follows`.
    #[must_use]
    pub fn prompt_follows(mut self, prompt_follows: impl Into<bool>) -> Self {
        self.prompt_follows = Some(prompt_follows.into());
        self
    }

    /// Sets `repositories`.
    #[must_use]
    pub fn repositories(mut self, repositories: impl Into<Vec<CodeRepositoryInput>>) -> Self {
        self.repositories = Some(repositories.into());
        self
    }

    /// Sets `visibility`.
    #[must_use]
    pub fn visibility(mut self, visibility: impl Into<CodeVisibilityDto>) -> Self {
        self.visibility = Some(Some(visibility.into()));
        self
    }

    /// Sends `visibility` as `null`, clearing it.
    #[must_use]
    pub fn clear_visibility(mut self) -> Self {
        self.visibility = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateCodeSessionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("agent")?;
        let field_1 = fields.nullable("effort")?;
        let field_2 = fields.nullable("handoff")?;
        let field_3 = fields.nullable("model")?;
        let field_4 = fields.nullable("permission_mode")?;
        let field_5 = fields.nullable("profile")?;
        let field_6 = fields.optional("prompt")?;
        let field_7 = fields.optional("prompt_follows")?;
        let field_8 = fields.optional("repositories")?;
        let field_9 = fields.nullable("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            effort: field_1,
            handoff: field_2,
            model: field_3,
            permission_mode: field_4,
            profile: field_5,
            prompt: field_6,
            prompt_follows: field_7,
            repositories: field_8,
            visibility: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateCodeSessionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        crate::models::codec::put_some(out, "effort", &self.effort)?;
        crate::models::codec::put_some(out, "handoff", &self.handoff)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "permission_mode", &self.permission_mode)?;
        crate::models::codec::put_some(out, "profile", &self.profile)?;
        crate::models::codec::put_some(out, "prompt", &self.prompt)?;
        crate::models::codec::put_some(out, "prompt_follows", &self.prompt_follows)?;
        crate::models::codec::put_some(out, "repositories", &self.repositories)?;
        crate::models::codec::put_some(out, "visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateCodeSessionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateCodeSessionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
