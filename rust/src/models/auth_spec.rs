// this file is @generated
use super::{auth_provider::AuthProvider, oidc_client_kind::OidcClientKind};

/// OIDC authentication for a container app.
///
/// When present and `enabled`, the operator provisions an OIDC client in the
/// harbor's organization realm and injects its configuration into the pod as
/// environment variables (`OIDC_ISSUER_URL`, `OIDC_CLIENT_ID`, `OIDC_SCOPES`,
/// and — for `Confidential` clients — `OIDC_CLIENT_SECRET`). The container is
/// responsible for performing the OIDC flow itself against that config.
///
/// The provisioned client is deleted when the app is removed or when `enabled`
/// flips to false.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AuthSpec {
    /// Paths the identity provider may redirect back to, on each of the app's
    /// hostnames (e.g. `/auth/callback`). Empty = any path on the app's own
    /// hostnames.
    pub callback_paths: Option<Vec<String>>,

    pub client_kind: Option<OidcClientKind>,

    /// Whether the operator provisions an OIDC client for this app.
    pub enabled: Option<bool>,

    /// Absolute redirect URIs accepted on top of the app's hostnames, e.g. a
    /// local development callback.
    pub extra_redirect_uris: Option<Vec<String>>,

    pub provider: Option<AuthProvider>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            callback_paths: None,
            client_kind: None,
            enabled: None,
            extra_redirect_uris: None,
            provider: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `callback_paths`.
    #[must_use]
    pub fn callback_paths(mut self, callback_paths: impl Into<Vec<String>>) -> Self {
        self.callback_paths = Some(callback_paths.into());
        self
    }

    /// Sets `client_kind`.
    #[must_use]
    pub fn client_kind(mut self, client_kind: impl Into<OidcClientKind>) -> Self {
        self.client_kind = Some(client_kind.into());
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `extra_redirect_uris`.
    #[must_use]
    pub fn extra_redirect_uris(mut self, extra_redirect_uris: impl Into<Vec<String>>) -> Self {
        self.extra_redirect_uris = Some(extra_redirect_uris.into());
        self
    }

    /// Sets `provider`.
    #[must_use]
    pub fn provider(mut self, provider: impl Into<AuthProvider>) -> Self {
        self.provider = Some(provider.into());
        self
    }
}

impl crate::models::codec::Decode for AuthSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("callbackPaths")?;
        let field_1 = fields.optional("clientKind")?;
        let field_2 = fields.optional("enabled")?;
        let field_3 = fields.optional("extraRedirectUris")?;
        let field_4 = fields.optional("provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            callback_paths: field_0,
            client_kind: field_1,
            enabled: field_2,
            extra_redirect_uris: field_3,
            provider: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuthSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "callbackPaths", &self.callback_paths)?;
        crate::models::codec::put_some(out, "clientKind", &self.client_kind)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "extraRedirectUris", &self.extra_redirect_uris)?;
        crate::models::codec::put_some(out, "provider", &self.provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuthSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuthSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
