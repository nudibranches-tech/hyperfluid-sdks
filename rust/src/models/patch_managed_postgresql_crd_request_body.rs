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
}
