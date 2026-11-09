// this file is @generated

/// Register on a single repository. Requires the far broader
/// `Administration: read & write` App permission.
#[derive(Clone, Debug, PartialEq)]
pub struct GithubRunnerScopeRepoVariant {
    pub kind: String,

    /// Repository name.
    pub name: String,

    /// Repository owner (user or organization login).
    pub owner: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerScopeRepoVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, owner: impl Into<String>) -> Self {
        Self {
            kind: "repo".into(),
            name: name.into(),
            owner: owner.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubRunnerScopeRepoVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("owner")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            owner: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubRunnerScopeRepoVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("owner", &self.owner)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubRunnerScopeRepoVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubRunnerScopeRepoVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
