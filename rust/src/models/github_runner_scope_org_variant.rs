// this file is @generated

/// Register at the GitHub organization level — the preferred scope (the
/// GitHub App needs only `Self-hosted runners: read & write`).
#[derive(Clone, Debug, PartialEq)]
pub struct GithubRunnerScopeOrgVariant {
    pub kind: String,

    /// GitHub organization login (e.g. `nudibranches-tech`).
    pub login: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubRunnerScopeOrgVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(login: impl Into<String>) -> Self {
        Self {
            kind: "org".into(),
            login: login.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubRunnerScopeOrgVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("login")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            login: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubRunnerScopeOrgVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("login", &self.login)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubRunnerScopeOrgVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubRunnerScopeOrgVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
