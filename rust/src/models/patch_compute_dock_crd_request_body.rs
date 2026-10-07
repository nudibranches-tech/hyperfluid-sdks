// this file is @generated
use serde::{Deserialize, Serialize};

use super::{auto_suspend_input::AutoSuspendInput, partition_input::PartitionInput};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchComputeDockCrdRequestBody {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub auto_suspend: Option<Option<AutoSuspendInput>>,

    /// Optional description (DB-only, not stored in CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub enabled: Option<Option<bool>>,

    /// Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub home_size: Option<Option<String>>,

    /// Replace the partition set (full replace). `None` leaves it as-is; an
    /// empty array is rejected — a dock must keep at least one partition.
    ///
    /// Note: dropping a name does NOT delete its NodeSet — the compute nodes
    /// keep running (and billing) until the operator prunes the now-
    /// unreferenced NodeSet on its own schedule. The response's
    /// `orphaned_partitions` lists every name this call dropped so the caller
    /// never mistakes "removed from spec" for "torn down".
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub partitions: Option<Option<Vec<PartitionInput>>>,

    /// User-defined tags (DB-only, not stored in CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Replace the Slinky image tag. `None` leaves it as-is.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub version: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchComputeDockCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            auto_suspend: None,
            description: None,
            enabled: None,
            home_size: None,
            partitions: None,
            tags: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}
