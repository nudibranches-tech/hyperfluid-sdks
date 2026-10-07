// this file is @generated
use serde::{Deserialize, Serialize};

use super::network_isolation_view::NetworkIsolationView;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HarborNetworkIsolationResponse {
    pub network_isolation: NetworkIsolationView,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborNetworkIsolationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(network_isolation: NetworkIsolationView) -> Self {
        Self {
            network_isolation,
            extra: serde_json::Map::new(),
        }
    }
}
