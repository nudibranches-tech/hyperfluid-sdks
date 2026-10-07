// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PatchComputeDockCrdResponse {
    /// Partition names this patch dropped from `spec.slurm.partitions` that
    /// are STILL RUNNING nodes (and still billing): a `partitions` full
    /// replace only stops the operator from referencing a name going
    /// forward, it does not delete the NodeSet. The operator prunes the
    /// orphaned NodeSet on its own reconcile schedule; a name here stops
    /// appearing once that teardown lands (a subsequent `GET` also drops it
    /// from the live `partitions` status). Always empty when this patch left
    /// `partitions` untouched.
    pub orphaned_partitions: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchComputeDockCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(orphaned_partitions: Vec<String>) -> Self {
        Self {
            orphaned_partitions,
            extra: serde_json::Map::new(),
        }
    }
}
