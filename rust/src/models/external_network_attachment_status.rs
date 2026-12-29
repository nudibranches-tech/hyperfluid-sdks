// this file is @generated
use super::external_network_pod_address::ExternalNetworkPodAddress;

/// Observed state of one attachment (`status.externalNetworks[]`), written by
/// the platform only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExternalNetworkAttachmentStatus {
    /// `Attached`: whether the app is attached to the network. Its reason says why it is not, such
    /// as `NetworkNotFound`, `EnvironmentNotAllowed`, `DestinationNotOffered` or `RangeExhausted`.
    pub conditions: Option<Vec<std::collections::HashMap<String, serde_json::Value>>>,

    pub network: String,

    /// Pods holding an address, as the agent's leases report.
    pub pods: Option<Vec<ExternalNetworkPodAddress>>,

    /// The CIDR carved for the app. Absent until an allocation exists.
    pub range: Option<String>,

    /// Digest of the rules rendered in the NAD (`sha256:<hex>`).
    pub rules_digest: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExternalNetworkAttachmentStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(network: impl Into<String>) -> Self {
        Self {
            conditions: None,
            network: network.into(),
            pods: None,
            range: None,
            rules_digest: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExternalNetworkAttachmentStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("conditions")?;
        let field_1 = fields.required("network")?;
        let field_2 = fields.optional("pods")?;
        let field_3 = fields.optional("range")?;
        let field_4 = fields.optional("rulesDigest")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            network: field_1,
            pods: field_2,
            range: field_3,
            rules_digest: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExternalNetworkAttachmentStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("network", &self.network)?;
        crate::models::codec::put_some(out, "pods", &self.pods)?;
        crate::models::codec::put_some(out, "range", &self.range)?;
        crate::models::codec::put_some(out, "rulesDigest", &self.rules_digest)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExternalNetworkAttachmentStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExternalNetworkAttachmentStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
