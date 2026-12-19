// this file is @generated

/// One address a pod of the app holds on the network.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalNetworkPodAddress {
    pub address: String,

    pub mac: String,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalNetworkPodAddress {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        address: impl Into<String>,
        mac: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            address: address.into(),
            mac: mac.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExternalNetworkPodAddress {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("address")?;
        let field_1 = fields.required("mac")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            address: field_0,
            mac: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalNetworkPodAddress {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("address", &self.address)?;
        out.put("mac", &self.mac)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalNetworkPodAddress {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalNetworkPodAddress {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
