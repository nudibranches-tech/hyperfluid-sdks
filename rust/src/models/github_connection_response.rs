// this file is @generated

/// Metadata for a stored `GithubConnection` (never includes the credential).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GithubConnectionResponse {
    /// GitHub base URL (`https://github.com` unless GHES).
    pub base_url: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `"pat"` or `"github_app"`.
    pub kind: String,

    /// Connection name (leaf, as used in `CreateGithubRunnerRequest.connection`).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GithubConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        base_url: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        kind: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            base_url: base_url.into(),
            created_at,
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GithubConnectionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("base_url")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_url: field_0,
            created_at: field_1,
            kind: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GithubConnectionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("base_url", &self.base_url)?;
        out.put("created_at", &self.created_at)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GithubConnectionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GithubConnectionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
