// this file is @generated
use super::connector_descriptor_response::ConnectorDescriptorResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListConnectorsResponse {
    pub connectors: Vec<ConnectorDescriptorResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListConnectorsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(connectors: Vec<ConnectorDescriptorResponse>) -> Self {
        Self {
            connectors,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListConnectorsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connectors")?;
        let rest = fields.rest()?;
        Ok(Self {
            connectors: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListConnectorsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connectors", &self.connectors)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListConnectorsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListConnectorsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
