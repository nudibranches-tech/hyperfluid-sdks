// this file is @generated
use serde::{Deserialize, Serialize};

/// Live node counts for one partition, mirrored from the CRD status by the
/// operator. Deliberately typed rather than passed through as raw JSON: this is
/// the only per-partition readiness signal the console and `hfctl` have.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ComputeDockPartitionStatus {
    /// Partition name, matching the dock's CRD spec.
    pub name: String,

    /// Compute nodes currently `Ready`.
    ///
    /// The alias is load-bearing: the operator serialises the CRD's
    /// `PartitionStatus` into the jsonb column, and that type is camelCase. No
    /// `serde(default)` on purpose — a shape this can no longer read must
    /// surface as "no counts yet", never as a confident `0`.
    pub ready_nodes: i32,

    /// Desired replicas for this partition.
    pub total_nodes: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockPartitionStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, ready_nodes: i32, total_nodes: i32) -> Self {
        Self {
            name: name.into(),
            ready_nodes,
            total_nodes,
            extra: serde_json::Map::new(),
        }
    }
}
