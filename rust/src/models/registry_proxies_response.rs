// this file is @generated
use super::registry_proxy_response::RegistryProxyResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryProxiesResponse {
    pub proxies: Vec<RegistryProxyResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProxiesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(proxies: Vec<RegistryProxyResponse>) -> Self {
        Self {
            proxies,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryProxiesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("proxies")?;
        let rest = fields.rest()?;
        Ok(Self {
            proxies: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryProxiesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("proxies", &self.proxies)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryProxiesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryProxiesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
