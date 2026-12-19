// this file is @generated
use super::external_network_response::ExternalNetworkResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListExternalNetworksResponse {
    pub external_networks: Vec<ExternalNetworkResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListExternalNetworksResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(external_networks: Vec<ExternalNetworkResponse>) -> Self {
        Self {
            external_networks,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListExternalNetworksResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("external_networks")?;
        let rest = fields.rest()?;
        Ok(Self {
            external_networks: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListExternalNetworksResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("external_networks", &self.external_networks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListExternalNetworksResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListExternalNetworksResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
