// this file is @generated
use super::connection_preset::ConnectionPreset;

#[derive(Clone, Debug, PartialEq)]
pub struct OrganizationConnectionSpec {
    pub client_id: String,

    pub client_secret: String,

    pub display_name: String,

    pub issuer_url: Option<Option<String>>,

    pub preset: ConnectionPreset,

    pub scopes: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationConnectionSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        client_secret: impl Into<String>,
        display_name: impl Into<String>,
        preset: impl Into<ConnectionPreset>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            client_secret: client_secret.into(),
            display_name: display_name.into(),
            issuer_url: None,
            preset: preset.into(),
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `issuer_url`.
    #[must_use]
    pub fn issuer_url(mut self, issuer_url: impl Into<String>) -> Self {
        self.issuer_url = Some(Some(issuer_url.into()));
        self
    }

    /// Sends `issuer_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_issuer_url(mut self) -> Self {
        self.issuer_url = Some(None);
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<String>) -> Self {
        self.scopes = Some(Some(scopes.into()));
        self
    }

    /// Sends `scopes` as `null`, clearing it.
    #[must_use]
    pub fn clear_scopes(mut self) -> Self {
        self.scopes = Some(None);
        self
    }
}

impl crate::models::codec::Decode for OrganizationConnectionSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.required("client_secret")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.nullable("issuer_url")?;
        let field_4 = fields.required("preset")?;
        let field_5 = fields.nullable("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            client_secret: field_1,
            display_name: field_2,
            issuer_url: field_3,
            preset: field_4,
            scopes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationConnectionSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        out.put("client_secret", &self.client_secret)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "issuer_url", &self.issuer_url)?;
        out.put("preset", &self.preset)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationConnectionSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationConnectionSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
