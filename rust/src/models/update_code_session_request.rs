// this file is @generated
use super::{
    code_permission_mode_dto::CodePermissionModeDto, code_repository_input::CodeRepositoryInput,
    code_visibility_dto::CodeVisibilityDto,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateCodeSessionRequest {
    /// Repositories to add, validated as on create (10 in all at most, each
    /// with a credential serving its host). The sandbox clones them when it
    /// next starts, between turns; `repositories[].cloned` reports it.
    pub add_repositories: Option<Vec<CodeRepositoryInput>>,

    pub permission_mode: Option<Option<CodePermissionModeDto>>,

    /// `true` puts the sandbox to sleep, `false` wakes it.
    pub suspended: Option<Option<bool>>,

    /// A rename: the title opencode generates never replaces it.
    pub title: Option<Option<String>>,

    pub visibility: Option<Option<CodeVisibilityDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateCodeSessionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            add_repositories: None,
            permission_mode: None,
            suspended: None,
            title: None,
            visibility: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `add_repositories`.
    #[must_use]
    pub fn add_repositories(
        mut self,
        add_repositories: impl Into<Vec<CodeRepositoryInput>>,
    ) -> Self {
        self.add_repositories = Some(add_repositories.into());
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

    /// Sets `suspended`.
    #[must_use]
    pub fn suspended(mut self, suspended: impl Into<bool>) -> Self {
        self.suspended = Some(Some(suspended.into()));
        self
    }

    /// Sends `suspended` as `null`, clearing it.
    #[must_use]
    pub fn clear_suspended(mut self) -> Self {
        self.suspended = Some(None);
        self
    }

    /// Sets `title`.
    #[must_use]
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(Some(title.into()));
        self
    }

    /// Sends `title` as `null`, clearing it.
    #[must_use]
    pub fn clear_title(mut self) -> Self {
        self.title = Some(None);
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

impl crate::models::codec::Decode for UpdateCodeSessionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("add_repositories")?;
        let field_1 = fields.nullable("permission_mode")?;
        let field_2 = fields.nullable("suspended")?;
        let field_3 = fields.nullable("title")?;
        let field_4 = fields.nullable("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            add_repositories: field_0,
            permission_mode: field_1,
            suspended: field_2,
            title: field_3,
            visibility: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateCodeSessionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "add_repositories", &self.add_repositories)?;
        crate::models::codec::put_some(out, "permission_mode", &self.permission_mode)?;
        crate::models::codec::put_some(out, "suspended", &self.suspended)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::put_some(out, "visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateCodeSessionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateCodeSessionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
