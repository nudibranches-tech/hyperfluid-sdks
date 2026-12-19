// this file is @generated
use super::external_destination_response::ExternalDestinationResponse;

/// An external network the environment may attach apps to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalNetworkResponse {
    pub description: Option<String>,

    pub destinations: Vec<ExternalDestinationResponse>,

    pub display_name: Option<String>,

    /// The network id: what `network.external_networks[].network` names.
    pub name: String,

    /// Whether the platform declared the network usable now.
    pub ready: bool,

    /// The VLAN's IPv4 subnet.
    pub subnet: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalNetworkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destinations: Vec<ExternalDestinationResponse>,
        name: impl Into<String>,
        ready: bool,
        subnet: impl Into<String>,
    ) -> Self {
        Self {
            description: None,
            destinations,
            display_name: None,
            name: name.into(),
            ready,
            subnet: subnet.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExternalNetworkResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.required("destinations")?;
        let field_2 = fields.optional("display_name")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("ready")?;
        let field_5 = fields.required("subnet")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            destinations: field_1,
            display_name: field_2,
            name: field_3,
            ready: field_4,
            subnet: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalNetworkResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("destinations", &self.destinations)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("name", &self.name)?;
        out.put("ready", &self.ready)?;
        out.put("subnet", &self.subnet)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalNetworkResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalNetworkResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
