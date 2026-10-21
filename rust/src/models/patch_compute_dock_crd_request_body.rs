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

    /// Sets `auto_suspend`.
    #[must_use]
    pub fn auto_suspend(mut self, auto_suspend: impl Into<AutoSuspendInput>) -> Self {
        self.auto_suspend = Some(Some(auto_suspend.into()));
        self
    }

    /// Sends `auto_suspend` as `null`, clearing it.
    #[must_use]
    pub fn clear_auto_suspend(mut self) -> Self {
        self.auto_suspend = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(Some(enabled.into()));
        self
    }

    /// Sends `enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_enabled(mut self) -> Self {
        self.enabled = Some(None);
        self
    }

    /// Sets `home_size`.
    #[must_use]
    pub fn home_size(mut self, home_size: impl Into<String>) -> Self {
        self.home_size = Some(Some(home_size.into()));
        self
    }

    /// Sends `home_size` as `null`, clearing it.
    #[must_use]
    pub fn clear_home_size(mut self) -> Self {
        self.home_size = Some(None);
        self
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<Vec<PartitionInput>>) -> Self {
        self.partitions = Some(Some(partitions.into()));
        self
    }

    /// Sends `partitions` as `null`, clearing it.
    #[must_use]
    pub fn clear_partitions(mut self) -> Self {
        self.partitions = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }
}
