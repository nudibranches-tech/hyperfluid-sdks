// this file is @generated

/// A repository to clone into a workstation. Used both at create time (for the
/// additional repositories) and by the add-a-repository endpoint.
#[derive(Clone, Debug, PartialEq)]
pub struct WorkstationRepositoryInput {
    /// SCM provider: `github`, `gitlab` or `forgejo`. Must match the
    /// workstation's primary provider — the in-pod git credential helper is
    /// host-blind, so a single token has to work for every repository. With
    /// `gitlab` that means the same instance too, self-managed or not.
    pub provider: Option<Option<String>>,

    /// Branch/tag to check out. Defaults to `main`.
    pub repo_ref: Option<Option<String>>,

    /// http(s) clone URL.
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationRepositoryInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(url: impl Into<String>) -> Self {
        Self {
            provider: None,
            repo_ref: None,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `provider`.
    #[must_use]
    pub fn provider(mut self, provider: impl Into<String>) -> Self {
        self.provider = Some(Some(provider.into()));
        self
    }

    /// Sends `provider` as `null`, clearing it.
    #[must_use]
    pub fn clear_provider(mut self) -> Self {
        self.provider = Some(None);
        self
    }

    /// Sets `repo_ref`.
    #[must_use]
    pub fn repo_ref(mut self, repo_ref: impl Into<String>) -> Self {
        self.repo_ref = Some(Some(repo_ref.into()));
        self
    }

    /// Sends `repo_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_repo_ref(mut self) -> Self {
        self.repo_ref = Some(None);
        self
    }
}

impl crate::models::codec::Decode for WorkstationRepositoryInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("provider")?;
        let field_1 = fields.nullable("repo_ref")?;
        let field_2 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            provider: field_0,
            repo_ref: field_1,
            url: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationRepositoryInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "provider", &self.provider)?;
        crate::models::codec::put_some(out, "repo_ref", &self.repo_ref)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationRepositoryInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationRepositoryInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
