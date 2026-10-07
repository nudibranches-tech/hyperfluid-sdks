// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ManagedPostgresqlCrdSpecResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_retention: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backup_schedule: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    pub enable_superuser_access: bool,

    pub engine: String,

    pub expose_to_internet: bool,

    pub has_backup: bool,

    pub has_pooler: bool,

    pub instances: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_class: Option<String>,

    pub storage_size: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enable_superuser_access: bool,
        engine: impl Into<String>,
        expose_to_internet: bool,
        has_backup: bool,
        has_pooler: bool,
        instances: i32,
        storage_size: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            backup_retention: None,
            backup_schedule: None,
            cpu_limit: None,
            cpu_request: None,
            enable_superuser_access,
            engine: engine.into(),
            expose_to_internet,
            has_backup,
            has_pooler,
            instances,
            memory_limit: None,
            memory_request: None,
            storage_class: None,
            storage_size: storage_size.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}
