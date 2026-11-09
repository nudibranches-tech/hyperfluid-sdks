// this file is @generated
use super::dev_workstation_network_response::DevWorkstationNetworkResponse;

/// Response for `GET /api/dev/workstations/{id}/egress` and the network PATCH.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationEgressResponse {
    /// The FQDN allow-list the operator actually rendered into the
    /// `CiliumNetworkPolicy` on its most recent successful apply.
    pub effective_fqdns: Vec<String>,

    pub network: DevWorkstationNetworkResponse,

    /// `true` when the CR's `spec` has moved ahead of what the operator last
    /// observed (`status.egressObservedGeneration != metadata.generation`) —
    /// i.e. `effective_fqdns` may not reflect `network` yet.
    pub pending: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationEgressResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effective_fqdns: Vec<String>,
        network: DevWorkstationNetworkResponse,
        pending: bool,
    ) -> Self {
        Self {
            effective_fqdns,
            network,
            pending,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationEgressResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("effective_fqdns")?;
        let field_1 = fields.required("network")?;
        let field_2 = fields.required("pending")?;
        let rest = fields.rest()?;
        Ok(Self {
            effective_fqdns: field_0,
            network: field_1,
            pending: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationEgressResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("effective_fqdns", &self.effective_fqdns)?;
        out.put("network", &self.network)?;
        out.put("pending", &self.pending)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationEgressResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationEgressResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
