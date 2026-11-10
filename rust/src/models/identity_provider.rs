// this file is @generated
use super::identity_provider_kind::IdentityProviderKind;

/// A brokered identity provider as returned to API callers. The client secret
/// is deliberately absent — it is write-only and lives only in Keycloak.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IdentityProvider {
    /// Stable identifier and Keycloak alias (e.g. `github`).
    pub alias: String,

    pub client_id: String,

    pub display_name: String,

    pub enabled: bool,

    pub kind: IdentityProviderKind,

    /// Issuer/base URL, present only for a custom OIDC provider.
    pub oidc_base_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IdentityProvider {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        alias: impl Into<String>,
        client_id: impl Into<String>,
        display_name: impl Into<String>,
        enabled: bool,
        kind: impl Into<IdentityProviderKind>,
    ) -> Self {
        Self {
            alias: alias.into(),
            client_id: client_id.into(),
            display_name: display_name.into(),
            enabled,
            kind: kind.into(),
            oidc_base_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IdentityProvider {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("alias")?;
        let field_1 = fields.required("client_id")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.optional("oidc_base_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            alias: field_0,
            client_id: field_1,
            display_name: field_2,
            enabled: field_3,
            kind: field_4,
            oidc_base_url: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IdentityProvider {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("alias", &self.alias)?;
        out.put("client_id", &self.client_id)?;
        out.put("display_name", &self.display_name)?;
        out.put("enabled", &self.enabled)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "oidc_base_url", &self.oidc_base_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IdentityProvider {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IdentityProvider {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
