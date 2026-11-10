// this file is @generated

/// One repository of a workstation, as the console shows it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationRepositoryResponse {
    /// Directory the repo is cloned into, relative to `/workspace`. This is the
    /// value to pass as the `repo` parameter on the git and file endpoints.
    pub dir: String,

    /// `null` for the primary repository: it has no row of its own and cannot be
    /// removed (it is the workstation's identity, fixed at create time).
    pub id: Option<uuid::Uuid>,

    pub is_primary: bool,

    pub provider: String,

    pub repo_ref: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dir: impl Into<String>,
        is_primary: bool,
        provider: impl Into<String>,
        repo_ref: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            dir: dir.into(),
            id: None,
            is_primary,
            provider: provider.into(),
            repo_ref: repo_ref.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationRepositoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dir")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("is_primary")?;
        let field_3 = fields.required("provider")?;
        let field_4 = fields.required("repo_ref")?;
        let field_5 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            dir: field_0,
            id: field_1,
            is_primary: field_2,
            provider: field_3,
            repo_ref: field_4,
            url: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationRepositoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dir", &self.dir)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("is_primary", &self.is_primary)?;
        out.put("provider", &self.provider)?;
        out.put("repo_ref", &self.repo_ref)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationRepositoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationRepositoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
