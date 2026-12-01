// this file is @generated
use super::{
    code_permission_mode_dto::CodePermissionModeDto, code_secret_ref_dto::CodeSecretRefDto,
};

/// A fork carries the source's conversation and repository list, nothing
/// else: its workspace is a fresh one, each repository cloned on a new working
/// branch with the forker's own credentials, under the forker's own profile.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ForkCodeSessionRequest {
    pub agent: Option<Option<String>>,

    /// Your own credential per repository name. Required for each
    /// credentialed repository of another member's session (theirs never
    /// follows the fork) unless it is on the in-cluster forge; the owner's
    /// fork keeps the source's.
    pub credentials: Option<std::collections::HashMap<String, CodeSecretRefDto>>,

    pub effort: Option<Option<String>>,

    pub model: Option<Option<String>>,

    pub permission_mode: Option<Option<CodePermissionModeDto>>,

    /// Sandbox profile name, one the caller may use; absent = the built-in
    /// Default, never the source's.
    pub profile: Option<Option<String>>,

    /// Optional first prompt of the fork, queued until it is ready.
    pub prompt: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForkCodeSessionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            agent: None,
            credentials: None,
            effort: None,
            model: None,
            permission_mode: None,
            profile: None,
            prompt: None,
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

    /// Sets `credentials`.
    #[must_use]
    pub fn credentials(
        mut self,
        credentials: impl Into<std::collections::HashMap<String, CodeSecretRefDto>>,
    ) -> Self {
        self.credentials = Some(credentials.into());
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
        self.prompt = Some(Some(prompt.into()));
        self
    }

    /// Sends `prompt` as `null`, clearing it.
    #[must_use]
    pub fn clear_prompt(mut self) -> Self {
        self.prompt = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ForkCodeSessionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("agent")?;
        let field_1 = fields.optional("credentials")?;
        let field_2 = fields.nullable("effort")?;
        let field_3 = fields.nullable("model")?;
        let field_4 = fields.nullable("permission_mode")?;
        let field_5 = fields.nullable("profile")?;
        let field_6 = fields.nullable("prompt")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            credentials: field_1,
            effort: field_2,
            model: field_3,
            permission_mode: field_4,
            profile: field_5,
            prompt: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForkCodeSessionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        crate::models::codec::put_some(out, "credentials", &self.credentials)?;
        crate::models::codec::put_some(out, "effort", &self.effort)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "permission_mode", &self.permission_mode)?;
        crate::models::codec::put_some(out, "profile", &self.profile)?;
        crate::models::codec::put_some(out, "prompt", &self.prompt)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForkCodeSessionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForkCodeSessionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
