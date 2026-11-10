// this file is @generated
use super::network_isolation_view::NetworkIsolationView;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborNetworkIsolationResponse {
    pub network_isolation: NetworkIsolationView,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborNetworkIsolationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(network_isolation: impl Into<NetworkIsolationView>) -> Self {
        Self {
            network_isolation: network_isolation.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborNetworkIsolationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("network_isolation")?;
        let rest = fields.rest()?;
        Ok(Self {
            network_isolation: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborNetworkIsolationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("network_isolation", &self.network_isolation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborNetworkIsolationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborNetworkIsolationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
