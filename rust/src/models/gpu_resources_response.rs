// this file is @generated
use serde::{Deserialize, Serialize};

use super::{gpu_fleet_summary::GpuFleetSummary, gpu_node_view::GpuNodeView};

/// Cluster GPU inventory + allocation for the AI Gateway Resources tab.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpuResourcesResponse {
    /// Per-node inventory + allocation, one entry per `GpuNode` CR.
    pub nodes: Vec<GpuNodeView>,

    pub summary: GpuFleetSummary,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuResourcesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(nodes: Vec<GpuNodeView>, summary: GpuFleetSummary) -> Self {
        Self {
            nodes,
            summary,
            extra: serde_json::Map::new(),
        }
    }
}
