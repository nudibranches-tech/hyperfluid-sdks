// this file is @generated
use super::connection_preset::ConnectionPreset;

#[derive(Clone, Debug, PartialEq)]
pub struct PoolConnectionSpec {
    /// `HyperfluidOrganization` only: groups allowed in. Empty = every member.
    pub allowed_groups: Option<Vec<String>>,

    /// Not used by `HyperfluidOrganization`, whose client the operator manages.
    pub client_id: Option<String>,

    /// Secret Manager secret of the organization holding the client secret,
    /// resolved by the operator like a container app's env secret reference.
    pub client_secret_name: Option<String>,

    /// Label of the sign-in button. Absent = the preset's name.
    pub display_name: Option<String>,

    /// Required for `Oidc`; ignored by presets with a fixed issuer.
    pub issuer_url: Option<String>,

    /// Stable identifier, part of the callback URL registered at the provider.
    pub name: String,

    pub preset: ConnectionPreset,

    /// Space-separated scopes. Absent = the preset's scopes.
    pub scopes: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PoolConnectionSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, preset: impl Into<ConnectionPreset>) -> Self {
        Self {
            allowed_groups: None,
            client_id: None,
            client_secret_name: None,
            display_name: None,
            issuer_url: None,
            name: name.into(),
            preset: preset.into(),
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_groups`.
    #[must_use]
    pub fn allowed_groups(mut self, allowed_groups: impl Into<Vec<String>>) -> Self {
        self.allowed_groups = Some(allowed_groups.into());
        self
    }

    /// Sets `client_id`.
    #[must_use]
    pub fn client_id(mut self, client_id: impl Into<String>) -> Self {
        self.client_id = Some(client_id.into());
        self
    }

    /// Sets `client_secret_name`.
    #[must_use]
    pub fn client_secret_name(mut self, client_secret_name: impl Into<String>) -> Self {
        self.client_secret_name = Some(client_secret_name.into());
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(display_name.into());
        self
    }

    /// Sets `issuer_url`.
    #[must_use]
    pub fn issuer_url(mut self, issuer_url: impl Into<String>) -> Self {
        self.issuer_url = Some(issuer_url.into());
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<String>) -> Self {
        self.scopes = Some(scopes.into());
        self
    }
}

impl crate::models::codec::Decode for PoolConnectionSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowedGroups")?;
        let field_1 = fields.optional("clientId")?;
        let field_2 = fields.optional("clientSecretName")?;
        let field_3 = fields.optional("displayName")?;
        let field_4 = fields.optional("issuerUrl")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("preset")?;
        let field_7 = fields.optional("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_groups: field_0,
            client_id: field_1,
            client_secret_name: field_2,
            display_name: field_3,
            issuer_url: field_4,
            name: field_5,
            preset: field_6,
            scopes: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PoolConnectionSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowedGroups", &self.allowed_groups)?;
        crate::models::codec::put_some(out, "clientId", &self.client_id)?;
        crate::models::codec::put_some(out, "clientSecretName", &self.client_secret_name)?;
        crate::models::codec::put_some(out, "displayName", &self.display_name)?;
        crate::models::codec::put_some(out, "issuerUrl", &self.issuer_url)?;
        out.put("name", &self.name)?;
        out.put("preset", &self.preset)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PoolConnectionSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PoolConnectionSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
