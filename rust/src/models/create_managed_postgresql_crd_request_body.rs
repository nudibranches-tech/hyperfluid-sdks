// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    backup_policy::BackupPolicy, configuration_model::ConfigurationModel, engine::Engine,
    node_tier::NodeTier, pitr_request::PitrRequest, restore_from_backup::RestoreFromBackup,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateManagedPostgresqlCrdRequestBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_policy: Option<BackupPolicy>,

    /// BackupTarget to use for on-demand and scheduled backups. Required when
    /// `backup_policy` is `automated`. Optional for `manual`, where it enables
    /// on-demand backups (target only, no schedule).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_target_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub configuration: Option<ConfigurationModel>,

    /// Name of the application database to create inside the PostgreSQL cluster.
    /// Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
    pub database_name: String,

    /// Optional description for this database instance
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub engine: Option<Engine>,

    /// When true, the operator creates an external NodePort Service and publishes
    /// the endpoint. Defaults to false — clusters are private (in-cluster only)
    /// unless explicitly opted in.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expose_to_internet: Option<bool>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub node_tier: Option<NodeTier>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pitr: Option<PitrRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub restore: Option<RestoreFromBackup>,

    /// Storage capacity in GB (1-30)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_capacity: Option<i32>,

    /// User-defined tags
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// PostgreSQL major version (e.g. "17")
    #[serde(skip_serializing_if = "Option::is_none")]
    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(database_name: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            backup_policy: None,
            backup_target_id: None,
            configuration: None,
            database_name: database_name.into(),
            description: None,
            engine: None,
            expose_to_internet: None,
            name: name.into(),
            node_tier: None,
            pitr: None,
            restore: None,
            storage_capacity: None,
            tags: None,
            version: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backup_policy`.
    #[must_use]
    pub fn backup_policy(mut self, backup_policy: impl Into<BackupPolicy>) -> Self {
        self.backup_policy = Some(backup_policy.into());
        self
    }

    /// Sets `backup_target_id`.
    #[must_use]
    pub fn backup_target_id(mut self, backup_target_id: impl Into<uuid::Uuid>) -> Self {
        self.backup_target_id = Some(backup_target_id.into());
        self
    }

    /// Sets `configuration`.
    #[must_use]
    pub fn configuration(mut self, configuration: impl Into<ConfigurationModel>) -> Self {
        self.configuration = Some(configuration.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `engine`.
    #[must_use]
    pub fn engine(mut self, engine: impl Into<Engine>) -> Self {
        self.engine = Some(engine.into());
        self
    }

    /// Sets `expose_to_internet`.
    #[must_use]
    pub fn expose_to_internet(mut self, expose_to_internet: impl Into<bool>) -> Self {
        self.expose_to_internet = Some(expose_to_internet.into());
        self
    }

    /// Sets `node_tier`.
    #[must_use]
    pub fn node_tier(mut self, node_tier: impl Into<NodeTier>) -> Self {
        self.node_tier = Some(node_tier.into());
        self
    }

    /// Sets `pitr`.
    #[must_use]
    pub fn pitr(mut self, pitr: impl Into<PitrRequest>) -> Self {
        self.pitr = Some(pitr.into());
        self
    }

    /// Sets `restore`.
    #[must_use]
    pub fn restore(mut self, restore: impl Into<RestoreFromBackup>) -> Self {
        self.restore = Some(restore.into());
        self
    }

    /// Sets `storage_capacity`.
    #[must_use]
    pub fn storage_capacity(mut self, storage_capacity: impl Into<i32>) -> Self {
        self.storage_capacity = Some(storage_capacity.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(version.into());
        self
    }
}
