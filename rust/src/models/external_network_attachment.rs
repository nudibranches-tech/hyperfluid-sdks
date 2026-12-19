// this file is @generated

/// One attachment of a container app to an external network
/// (`spec.network.externalNetworks[]`). Absent or empty list means none.
#[derive(Clone, Debug, PartialEq)]
pub struct ExternalNetworkAttachment {
    /// Names of the destinations of that network the app may reach. Absent or
    /// empty: none, the app gets an address and reaches nothing.
    /// Distinct: a list set, enforced by the apiserver at no CEL cost.
    pub destinations: Option<Vec<String>>,

    /// `metadata.name` of the `ExternalNetwork`.
    pub network: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalNetworkAttachment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(network: impl Into<String>) -> Self {
        Self {
            destinations: None,
            network: network.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `destinations`.
    #[must_use]
    pub fn destinations(mut self, destinations: impl Into<Vec<String>>) -> Self {
        self.destinations = Some(destinations.into());
        self
    }
}

impl crate::models::codec::Decode for ExternalNetworkAttachment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("destinations")?;
        let field_1 = fields.required("network")?;
        let rest = fields.rest()?;
        Ok(Self {
            destinations: field_0,
            network: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalNetworkAttachment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "destinations", &self.destinations)?;
        out.put("network", &self.network)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalNetworkAttachment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalNetworkAttachment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
