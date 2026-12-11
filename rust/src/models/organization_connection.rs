// this file is @generated
use super::connection_preset::ConnectionPreset;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationConnection {
    pub client_id: String,

    pub display_name: String,

    pub issuer_url: Option<String>,

    pub preset: ConnectionPreset,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationConnection {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client_id: impl Into<String>,
        display_name: impl Into<String>,
        preset: impl Into<ConnectionPreset>,
    ) -> Self {
        Self {
            client_id: client_id.into(),
            display_name: display_name.into(),
            issuer_url: None,
            preset: preset.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationConnection {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.required("display_name")?;
        let field_2 = fields.optional("issuer_url")?;
        let field_3 = fields.required("preset")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            display_name: field_1,
            issuer_url: field_2,
            preset: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationConnection {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "issuer_url", &self.issuer_url)?;
        out.put("preset", &self.preset)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationConnection {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationConnection {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
