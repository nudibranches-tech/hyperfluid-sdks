// this file is @generated
use super::external_network_attachment::ExternalNetworkAttachment;

/// The `network` object of a create or patch request. Only the external
/// networks live here; the other network fields of the request stay flat.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ContainerAppNetworkInput {
    /// The external networks (ADR-0093) the app is attached to, with the
    /// destinations of each it may reach. Needs `external_network:attach` on
    /// the environment whenever it is set or changed. On create, absent or
    /// empty means none. On patch, absent leaves the attachments untouched and
    /// an empty list detaches every network. Refused with 422
    /// `EXTERNAL_NETWORK_NOT_FOUND`, `EXTERNAL_NETWORK_NOT_ALLOWED`,
    /// `EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED`, `EXTERNAL_NETWORK_DUPLICATE`
    /// or `EXTERNAL_NETWORK_REQUIRES_KATA`.
    pub external_networks: Option<Option<Vec<ExternalNetworkAttachment>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppNetworkInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            external_networks: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `external_networks`.
    #[must_use]
    pub fn external_networks(
        mut self,
        external_networks: impl Into<Vec<ExternalNetworkAttachment>>,
    ) -> Self {
        self.external_networks = Some(Some(external_networks.into()));
        self
    }

    /// Sends `external_networks` as `null`, clearing it.
    #[must_use]
    pub fn clear_external_networks(mut self) -> Self {
        self.external_networks = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ContainerAppNetworkInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("external_networks")?;
        let rest = fields.rest()?;
        Ok(Self {
            external_networks: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppNetworkInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "external_networks", &self.external_networks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppNetworkInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppNetworkInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
