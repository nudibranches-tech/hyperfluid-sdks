// this file is @generated
use super::workspace_mode::WorkspaceMode;

#[derive(Clone, Debug, PartialEq)]
pub struct SessionWorkspaceRequest {
    pub branch: Option<Option<String>>,

    pub create_worktree: Option<bool>,

    pub mode: WorkspaceMode,

    pub repo: String,

    pub worktree: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionWorkspaceRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<WorkspaceMode>, repo: impl Into<String>) -> Self {
        Self {
            branch: None,
            create_worktree: None,
            mode: mode.into(),
            repo: repo.into(),
            worktree: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `branch`.
    #[must_use]
    pub fn branch(mut self, branch: impl Into<String>) -> Self {
        self.branch = Some(Some(branch.into()));
        self
    }

    /// Sends `branch` as `null`, clearing it.
    #[must_use]
    pub fn clear_branch(mut self) -> Self {
        self.branch = Some(None);
        self
    }

    /// Sets `create_worktree`.
    #[must_use]
    pub fn create_worktree(mut self, create_worktree: impl Into<bool>) -> Self {
        self.create_worktree = Some(create_worktree.into());
        self
    }

    /// Sets `worktree`.
    #[must_use]
    pub fn worktree(mut self, worktree: impl Into<String>) -> Self {
        self.worktree = Some(Some(worktree.into()));
        self
    }

    /// Sends `worktree` as `null`, clearing it.
    #[must_use]
    pub fn clear_worktree(mut self) -> Self {
        self.worktree = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SessionWorkspaceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("branch")?;
        let field_1 = fields.optional("create_worktree")?;
        let field_2 = fields.required("mode")?;
        let field_3 = fields.required("repo")?;
        let field_4 = fields.nullable("worktree")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            create_worktree: field_1,
            mode: field_2,
            repo: field_3,
            worktree: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SessionWorkspaceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "branch", &self.branch)?;
        crate::models::codec::put_some(out, "create_worktree", &self.create_worktree)?;
        out.put("mode", &self.mode)?;
        out.put("repo", &self.repo)?;
        crate::models::codec::put_some(out, "worktree", &self.worktree)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SessionWorkspaceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SessionWorkspaceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
