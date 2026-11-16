// this file is @generated

/// Rename or move a file or folder, inside one clone or between two.
#[derive(Clone, Debug, PartialEq)]
pub struct MoveWorkstationPathRequest {
    /// Repo-relative path of the entry to move.
    pub from: String,

    /// Replace `to` when it is a file and `from` is a file too. Otherwise
    /// anything already at `to` is a 409.
    pub overwrite: Option<bool>,

    /// Clone directory `from` is relative to. Absent = the primary repository.
    pub repo: Option<Option<String>>,

    /// Repo-relative path it should have afterwards (its new name included).
    pub to: String,

    /// Clone directory `to` is relative to. Absent = the same clone as `from`.
    pub to_repo: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MoveWorkstationPathRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(from: impl Into<String>, to: impl Into<String>) -> Self {
        Self {
            from: from.into(),
            overwrite: None,
            repo: None,
            to: to.into(),
            to_repo: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `overwrite`.
    #[must_use]
    pub fn overwrite(mut self, overwrite: impl Into<bool>) -> Self {
        self.overwrite = Some(overwrite.into());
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

    /// Sets `to_repo`.
    #[must_use]
    pub fn to_repo(mut self, to_repo: impl Into<String>) -> Self {
        self.to_repo = Some(Some(to_repo.into()));
        self
    }

    /// Sends `to_repo` as `null`, clearing it.
    #[must_use]
    pub fn clear_to_repo(mut self) -> Self {
        self.to_repo = Some(None);
        self
    }
}

impl crate::models::codec::Decode for MoveWorkstationPathRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.optional("overwrite")?;
        let field_2 = fields.nullable("repo")?;
        let field_3 = fields.required("to")?;
        let field_4 = fields.nullable("to_repo")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            overwrite: field_1,
            repo: field_2,
            to: field_3,
            to_repo: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MoveWorkstationPathRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        crate::models::codec::put_some(out, "overwrite", &self.overwrite)?;
        crate::models::codec::put_some(out, "repo", &self.repo)?;
        out.put("to", &self.to)?;
        crate::models::codec::put_some(out, "to_repo", &self.to_repo)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MoveWorkstationPathRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MoveWorkstationPathRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
