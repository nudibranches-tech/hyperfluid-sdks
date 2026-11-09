// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateFolderRequest {
    /// Repo-relative path of the folder to create; missing parents are created
    /// too.
    pub path: String,

    /// Clone directory of the repository `path` is relative to. Absent = the
    /// primary repository.
    pub repo: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFolderRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>) -> Self {
        Self {
            path: path.into(),
            repo: None,
            extra: serde_json::Map::new(),
        }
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

impl crate::models::codec::Decode for CreateFolderRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("path")?;
        let field_1 = fields.nullable("repo")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            repo: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateFolderRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "repo", &self.repo)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateFolderRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateFolderRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
