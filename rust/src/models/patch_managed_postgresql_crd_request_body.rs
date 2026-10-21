// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    backup_policy::BackupPolicy, configuration_model::ConfigurationModel, node_tier::NodeTier,
    pitr_request::PitrRequest,
};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchManagedPostgresqlCrdRequestBody {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub backup_policy: Option<Option<BackupPolicy>>,

    /// Attach or change the backup target (by id). Enables on-demand backups on a
    /// previously target-less database. `None` leaves the current target unchanged.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub backup_target_id: Option<Option<uuid::Uuid>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub configuration: Option<Option<ConfigurationModel>>,

    /// Optional description (DB-only, not stored in CRD)
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// When false, no external NodePort Service is created and no public endpoint
    /// is published. Flippable after creation.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub expose_to_internet: Option<Option<bool>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub node_tier: Option<Option<NodeTier>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub pitr: Option<Option<PitrRequest>>,

    /// Storage capacity in GB (1-30)
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub storage_capacity: Option<Option<i32>>,

    /// User-defined tags (DB-only, not stored in CRD)
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchManagedPostgresqlCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            backup_policy: None,
            backup_target_id: None,
            configuration: None,
            description: None,
            expose_to_internet: None,
            node_tier: None,
            pitr: None,
            storage_capacity: None,
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backup_policy`.
    #[must_use]
    pub fn backup_policy(mut self, backup_policy: impl Into<BackupPolicy>) -> Self {
        self.backup_policy = Some(Some(backup_policy.into()));
        self
    }

    /// Sends `backup_policy` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_policy(mut self) -> Self {
        self.backup_policy = Some(None);
        self
    }

    /// Sets `backup_target_id`.
    #[must_use]
    pub fn backup_target_id(mut self, backup_target_id: impl Into<uuid::Uuid>) -> Self {
        self.backup_target_id = Some(Some(backup_target_id.into()));
        self
    }

    /// Sends `backup_target_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_backup_target_id(mut self) -> Self {
        self.backup_target_id = Some(None);
        self
    }

    /// Sets `configuration`.
    #[must_use]
    pub fn configuration(mut self, configuration: impl Into<ConfigurationModel>) -> Self {
        self.configuration = Some(Some(configuration.into()));
        self
    }

    /// Sends `configuration` as `null`, clearing it.
    #[must_use]
    pub fn clear_configuration(mut self) -> Self {
        self.configuration = Some(None);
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

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(Some(expose_to_internet.into()));
        self
    }

    /// Sends `expose_to_internet` as `null`, clearing it.
    #[must_use]
    pub fn clear_expose_to_internet(mut self) -> Self {
        self.expose_to_internet = Some(None);
        self
    }

    /// Sets `node_tier`.
    #[must_use]
    pub fn node_tier(mut self, node_tier: impl Into<NodeTier>) -> Self {
        self.node_tier = Some(Some(node_tier.into()));
        self
    }

    /// Sends `node_tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_node_tier(mut self) -> Self {
        self.node_tier = Some(None);
        self
    }

    /// Sets `pitr`.
    #[must_use]
    pub fn pitr(mut self, pitr: impl Into<PitrRequest>) -> Self {
        self.pitr = Some(Some(pitr.into()));
        self
    }

    /// Sends `pitr` as `null`, clearing it.
    #[must_use]
    pub fn clear_pitr(mut self) -> Self {
        self.pitr = Some(None);
        self
    }

    /// Sets `storage_capacity`.
    #[must_use]
    pub fn storage_capacity(mut self, storage_capacity: impl Into<i32>) -> Self {
        self.storage_capacity = Some(Some(storage_capacity.into()));
        self
    }

    /// Sends `storage_capacity` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_capacity(mut self) -> Self {
        self.storage_capacity = Some(None);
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
}
