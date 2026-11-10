// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SessionWorkspace {
    pub branch: String,

    pub directory: String,

    pub repo: String,

    pub worktree: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionWorkspace {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        branch: impl Into<String>,
        directory: impl Into<String>,
        repo: impl Into<String>,
        worktree: bool,
    ) -> Self {
        Self {
            branch: branch.into(),
            directory: directory.into(),
            repo: repo.into(),
            worktree,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SessionWorkspace {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("branch")?;
        let field_1 = fields.required("directory")?;
        let field_2 = fields.required("repo")?;
        let field_3 = fields.required("worktree")?;
        let rest = fields.rest()?;
        Ok(Self {
            branch: field_0,
            directory: field_1,
            repo: field_2,
            worktree: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SessionWorkspace {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("branch", &self.branch)?;
        out.put("directory", &self.directory)?;
        out.put("repo", &self.repo)?;
        out.put("worktree", &self.worktree)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SessionWorkspace {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SessionWorkspace {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
