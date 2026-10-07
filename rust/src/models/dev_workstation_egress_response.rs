// this file is @generated
use serde::{Deserialize, Serialize};

use super::dev_workstation_network_response::DevWorkstationNetworkResponse;

/// Response for `GET /api/dev/workstations/{id}/egress` and the network PATCH.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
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
    #[serde(flatten)]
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
