// this file is @generated
use serde::{Deserialize, Serialize};

use super::egress_flow_summary_dto::EgressFlowSummaryDto;

/// Aggregated egress flows for a workstation pod. Best-effort: Hubble
/// Relay's ring buffer, not a complete historical record — see the module doc.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DevWorkstationEgressFlowsResponse {
    pub flows: Vec<EgressFlowSummaryDto>,

    /// Effective lookback window this response covers, in seconds.
    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationEgressFlowsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flows: Vec<EgressFlowSummaryDto>, window_secs: i64) -> Self {
        Self {
            flows,
            window_secs,
            extra: serde_json::Map::new(),
        }
    }
}
