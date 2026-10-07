// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlBackupCrdResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_id: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_name: Option<String>,

    pub cluster_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cnpg_backup_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub method: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub stopped_at: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlBackupCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cluster_name: impl Into<String>, method: impl Into<String>) -> Self {
        Self {
            backup_id: None,
            backup_name: None,
            cluster_name: cluster_name.into(),
            cnpg_backup_name: None,
            error: None,
            method: method.into(),
            phase: None,
            started_at: None,
            stopped_at: None,
            target: None,
            extra: serde_json::Map::new(),
        }
    }
}
