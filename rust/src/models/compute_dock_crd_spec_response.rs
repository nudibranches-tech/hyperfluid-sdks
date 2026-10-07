// this file is @generated
use serde::{Deserialize, Serialize};

use super::compute_dock_crd_partition::ComputeDockCrdPartition;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ComputeDockCrdSpecResponse {
    pub accounting_enabled: bool,

    pub auto_suspend_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub auto_suspend_idle_minutes: Option<i32>,

    pub enabled: bool,

    pub engine: String,

    pub home_size: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub home_storage_class: Option<String>,

    pub login_enabled: bool,

    pub login_replicas: i32,

    pub partitions: Vec<ComputeDockCrdPartition>,

    pub rest_api_enabled: bool,

    pub rest_api_replicas: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub version: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        accounting_enabled: bool,
        auto_suspend_enabled: bool,
        enabled: bool,
        engine: impl Into<String>,
        home_size: impl Into<String>,
        login_enabled: bool,
        login_replicas: i32,
        partitions: Vec<ComputeDockCrdPartition>,
        rest_api_enabled: bool,
        rest_api_replicas: i32,
    ) -> Self {
        Self {
            accounting_enabled,
            auto_suspend_enabled,
            auto_suspend_idle_minutes: None,
            enabled,
            engine: engine.into(),
            home_size: home_size.into(),
            home_storage_class: None,
            login_enabled,
            login_replicas,
            partitions,
            rest_api_enabled,
            rest_api_replicas,
            version: None,
            extra: serde_json::Map::new(),
        }
    }
}
