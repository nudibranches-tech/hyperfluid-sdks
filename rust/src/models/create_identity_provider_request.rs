// this file is @generated
use super::identity_provider_kind::IdentityProviderKind;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateIdentityProviderRequest {
    pub alias: String,

    pub client_id: String,

    /// Required on create; pushed to Keycloak and never stored console-side.
    pub client_secret: String,

    pub display_name: String,

    pub enabled: Option<bool>,

    pub kind: IdentityProviderKind,

    /// Required when `kind` is `oidc`.
    pub oidc_base_url: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIdentityProviderRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alias: impl Into<String>,
        client_id: impl Into<String>,
        client_secret: impl Into<String>,
        display_name: impl Into<String>,
        kind: impl Into<IdentityProviderKind>,
    ) -> Self {
        Self {
            alias: alias.into(),
            client_id: client_id.into(),
            client_secret: client_secret.into(),
            display_name: display_name.into(),
            enabled: None,
            kind: kind.into(),
            oidc_base_url: None,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for CreateIdentityProviderRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("alias")?;
        let field_1 = fields.required("client_id")?;
        let field_2 = fields.required("client_secret")?;
        let field_3 = fields.required("display_name")?;
        let field_4 = fields.optional("enabled")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.nullable("oidc_base_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            alias: field_0,
            client_id: field_1,
            client_secret: field_2,
            display_name: field_3,
            enabled: field_4,
            kind: field_5,
            oidc_base_url: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateIdentityProviderRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("alias", &self.alias)?;
        out.put("client_id", &self.client_id)?;
        out.put("client_secret", &self.client_secret)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "oidc_base_url", &self.oidc_base_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateIdentityProviderRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateIdentityProviderRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
