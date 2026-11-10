// this file is @generated
use super::github_connection_credential_dto::GithubConnectionCredentialDto;

/// Request body for updating a `GithubConnection`.
///
/// Not `Serialize`, for the same reason as [`CreateGithubConnectionRequest`].
///
/// The credential is mandatory even when only the host is moving. A stored
/// credential is write-only — no endpoint hands one back — so there is nothing
/// to partially edit, and re-proving the replacement against the effective host
/// is what keeps "I updated the connection" from meaning "my pools start
/// failing at the next token refresh".
///
/// The name is not editable: it is what every pool's `connection_secret_name`
/// resolves through, so a rename is a delete plus a create, not an update.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdateGithubConnectionRequest {
    /// GitHub base URL. Absent keeps the stored host; changing it is refused
    /// while any runner pool still registers against the old one.
    pub base_url: Option<Option<String>>,

    pub credential: GithubConnectionCredentialDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateGithubConnectionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: impl Into<GithubConnectionCredentialDto>) -> Self {
        Self {
            base_url: None,
            credential: credential.into(),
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

impl crate::models::codec::Decode for UpdateGithubConnectionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("base_url")?;
        let field_1 = fields.required("credential")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_url: field_0,
            credential: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateGithubConnectionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_url", &self.base_url)?;
        out.put("credential", &self.credential)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateGithubConnectionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateGithubConnectionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
