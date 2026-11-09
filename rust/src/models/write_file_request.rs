// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct WriteFileRequest {
    /// Hash the client loaded. The write is rejected with 409 if the on-disk file
    /// has diverged since (the agent or terminal edited it). Omit to force-write.
    pub base_hash: Option<Option<String>>,

    pub content: String,

    /// Create a NEW file: the write is rejected with 409 when anything already
    /// exists at `path`, so "new file" in the tree can never clobber a file the
    /// listing does not show (an ignored `.env`, say).
    pub create_only: Option<bool>,

    pub path: String,

    /// Clone directory of the repository `path` is relative to. Absent = the
    /// primary repository.
    pub repo: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WriteFileRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            base_hash: None,
            content: content.into(),
            create_only: None,
            path: path.into(),
            repo: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_hash`.
    #[must_use]
    pub fn base_hash(mut self, base_hash: impl Into<String>) -> Self {
        self.base_hash = Some(Some(base_hash.into()));
        self
    }

    /// Sends `base_hash` as `null`, clearing it.
    #[must_use]
    pub fn clear_base_hash(mut self) -> Self {
        self.base_hash = Some(None);
        self
    }

    /// Sets `create_only`.
    #[must_use]
    pub fn create_only(mut self, create_only: impl Into<bool>) -> Self {
        self.create_only = Some(create_only.into());
        self
    }

    /// Sets `repo`.
    #[must_use]
    pub fn repo(mut self, repo: impl Into<String>) -> Self {
        self.repo = Some(Some(repo.into()));
        self
    }

    /// Sends `repo` as `null`, clearing it.
    #[must_use]
    pub fn clear_repo(mut self) -> Self {
        self.repo = Some(None);
        self
    }
}

impl crate::models::codec::Decode for WriteFileRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("base_hash")?;
        let field_1 = fields.required("content")?;
        let field_2 = fields.optional("create_only")?;
        let field_3 = fields.required("path")?;
        let field_4 = fields.nullable("repo")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_hash: field_0,
            content: field_1,
            create_only: field_2,
            path: field_3,
            repo: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WriteFileRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_hash", &self.base_hash)?;
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "create_only", &self.create_only)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "repo", &self.repo)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WriteFileRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WriteFileRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
