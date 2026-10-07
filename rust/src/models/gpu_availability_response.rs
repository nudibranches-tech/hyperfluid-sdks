// this file is @generated
use serde::{Deserialize, Serialize};

/// What the deploy surface needs to decide whether to offer the form at all,
/// and how big a GPU count it may offer (#3710).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpuAvailabilityResponse {
    /// Effective `max_gpus` for the org; `-1` = unlimited.
    pub budget: i64,

    /// `budget - held`, floored at 0; `-1` when unlimited.
    pub budget_remaining: i64,

    /// `model_serving_enabled` for this org (deployment flag AND entitlement).
    /// `false` → the surface explains custom models are not enabled here.
    pub entitled: bool,

    /// Allocatable GPUs across the whole fleet, cordoned nodes included.
    pub fleet_allocatable: i32,

    /// Free GPUs on SCHEDULABLE cluster nodes.
    pub fleet_free: i32,

    /// Allocatable GPUs on schedulable nodes — the denominator behind
    /// "0 of 4 available".
    pub fleet_schedulable_allocatable: i32,

    /// GPUs the org currently holds across every workload kind.
    pub held: i64,

    /// The largest GPU count that could be satisfied right now:
    /// `min(budget_remaining, fleet_free)`. The dialog must never offer more.
    pub max_grantable: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuAvailabilityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget: i64,
        budget_remaining: i64,
        entitled: bool,
        fleet_allocatable: i32,
        fleet_free: i32,
        fleet_schedulable_allocatable: i32,
        held: i64,
        max_grantable: i32,
    ) -> Self {
        Self {
            budget,
            budget_remaining,
            entitled,
            fleet_allocatable,
            fleet_free,
            fleet_schedulable_allocatable,
            held,
            max_grantable,
            extra: serde_json::Map::new(),
        }
    }
}
