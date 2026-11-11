// this file is @generated
use super::saml_settings::SamlSettings;

#[derive(Clone, Debug, PartialEq)]
pub struct UpdateIdentityProviderRequest {
    /// Required for `github`, `google` and `oidc`; must be absent for `saml`.
    pub client_id: Option<Option<String>>,

    /// Optional on update — when omitted or empty, the secret already stored in
    /// Keycloak is left untouched.
    pub client_secret: Option<Option<String>>,

    pub display_name: String,

    pub enabled: Option<bool>,

    pub oidc_base_url: Option<Option<String>>,

    pub saml: Option<Option<SamlSettings>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateIdentityProviderRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display_name: impl Into<String>) -> Self {
        Self {
            client_id: None,
            client_secret: None,
            display_name: display_name.into(),
            enabled: None,
            oidc_base_url: None,
            saml: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_id`.
    #[must_use]
    pub fn client_id(mut self, client_id: impl Into<String>) -> Self {
        self.client_id = Some(Some(client_id.into()));
        self
    }

    /// Sends `client_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_client_id(mut self) -> Self {
        self.client_id = Some(None);
        self
    }

    /// Sets `client_secret`.
    #[must_use]
    pub fn client_secret(mut self, client_secret: impl Into<String>) -> Self {
        self.client_secret = Some(Some(client_secret.into()));
        self
    }

    /// Sends `client_secret` as `null`, clearing it.
    #[must_use]
    pub fn clear_client_secret(mut self) -> Self {
        self.client_secret = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `oidc_base_url`.
    #[must_use]
    pub fn oidc_base_url(mut self, oidc_base_url: impl Into<String>) -> Self {
        self.oidc_base_url = Some(Some(oidc_base_url.into()));
        self
    }

    /// Sends `oidc_base_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_oidc_base_url(mut self) -> Self {
        self.oidc_base_url = Some(None);
        self
    }

    /// Sets `saml`.
    #[must_use]
    pub fn saml(mut self, saml: impl Into<SamlSettings>) -> Self {
        self.saml = Some(Some(saml.into()));
        self
    }

    /// Sends `saml` as `null`, clearing it.
    #[must_use]
    pub fn clear_saml(mut self) -> Self {
        self.saml = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateIdentityProviderRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("client_id")?;
        let field_1 = fields.nullable("client_secret")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.optional("enabled")?;
        let field_4 = fields.nullable("oidc_base_url")?;
        let field_5 = fields.nullable("saml")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            client_secret: field_1,
            display_name: field_2,
            enabled: field_3,
            oidc_base_url: field_4,
            saml: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateIdentityProviderRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "client_secret", &self.client_secret)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "oidc_base_url", &self.oidc_base_url)?;
        crate::models::codec::put_some(out, "saml", &self.saml)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateIdentityProviderRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateIdentityProviderRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
