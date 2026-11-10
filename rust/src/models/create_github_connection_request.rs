// this file is @generated
use super::github_connection_credential_dto::GithubConnectionCredentialDto;

/// Request body for creating a `GithubConnection`.
///
/// Not `Serialize` for the same reason as [`GithubConnectionCredentialDto`]:
/// it carries one.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateGithubConnectionRequest {
    /// GitHub base URL. Defaults to `https://github.com`; set for GHES.
    pub base_url: Option<Option<String>>,

    pub credential: GithubConnectionCredentialDto,

    /// Connection name — a DNS-1123-style label (lowercase alphanumerics and
    /// hyphens), unique per organization.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateGithubConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        credential: impl Into<GithubConnectionCredentialDto>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            base_url: None,
            credential: credential.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_url`.
    #[must_use]
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(Some(base_url.into()));
        self
    }

    /// Sends `base_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_base_url(mut self) -> Self {
        self.base_url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateGithubConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("base_url")?;
        let field_1 = fields.required("credential")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_url: field_0,
            credential: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateGithubConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_url", &self.base_url)?;
        out.put("credential", &self.credential)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateGithubConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateGithubConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
