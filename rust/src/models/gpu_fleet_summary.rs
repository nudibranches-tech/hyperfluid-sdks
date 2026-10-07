// this file is @generated
use serde::{Deserialize, Serialize};

/// Fleet-wide GPU aggregates — always visible to any authenticated org member
/// (shared physical infra, ADR-0023 §5).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpuFleetSummary {
    /// GPUs currently claimed by scheduled workloads (Σ per-node `allocated`).
    pub allocated: i32,

    /// GPUs free right now (Σ per-node `free`).
    pub free: i32,

    /// Number of GPU nodes in the fleet.
    pub node_count: i32,

    /// Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"),
    /// sorted, deduplicated.
    pub product_models: Vec<String>,

    /// Number of nodes currently schedulable (Ready & not cordoned/tainted).
    pub schedulable_count: i32,

    /// Total schedulable GPUs across the fleet (Σ per-node `allocatable`).
    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuFleetSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allocated: i32,
        free: i32,
        node_count: i32,
        product_models: Vec<String>,
        schedulable_count: i32,
        total: i32,
    ) -> Self {
        Self {
            allocated,
            free,
            node_count,
            product_models,
            schedulable_count,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
