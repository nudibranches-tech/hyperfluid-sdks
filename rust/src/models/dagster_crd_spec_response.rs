// this file is @generated
use serde::{Deserialize, Serialize};

/// The live `Dagster` CRD spec (source of truth in K8s), including fields the DB
/// does not cache (sleep_mode).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DagsterCrdSpecResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub code_location_image: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub compute_log_bucket: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub postgres_ref: Option<String>,

    pub sleep_mode: bool,

    pub webserver_replicas: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DagsterCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sleep_mode: bool, webserver_replicas: i32) -> Self {
        Self {
            code_location_image: None,
            compute_log_bucket: None,
            cpu_limit: None,
            cpu_request: None,
            memory_limit: None,
            memory_request: None,
            postgres_ref: None,
            sleep_mode,
            webserver_replicas,
            extra: serde_json::Map::new(),
        }
    }
}
