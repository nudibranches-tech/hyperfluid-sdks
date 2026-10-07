// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    airflow_crd_status_response::AirflowCrdStatusResponse,
    airflow_egress_request::AirflowEgressRequest,
};

/// The live `Airflow` CRD spec (source of truth in K8s), including fields the
/// DB does not cache (`sleep_mode`, the raw `dag_source` reference, egress,
/// config overrides, task quota) plus the operator-owned `status`.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AirflowCrdSpecResponse {
    /// `airflow.cfg` overrides (`section.key` → value); `None` = none set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub config: Option<std::collections::HashMap<String, String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub cpu_request: Option<String>,

    /// User-supplied bucket reference from `dag_source`, if any. `None` means
    /// either "not yet resolved" or "controller-provisioned" — the resolved
    /// name is available on the instance's `dag_bucket` (DB-cached status).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub dag_bucket_ref: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress: Option<AirflowEgressRequest>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_limit: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub memory_request: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub postgres_ref: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    pub sleep_mode: bool,

    pub status: AirflowCrdStatusResponse,

    /// `count/pods` ceiling of the task namespace; `None` = platform default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_quota_max_pods: Option<i32>,

    pub triggerer_enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowCrdSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        sleep_mode: bool,
        status: AirflowCrdStatusResponse,
        triggerer_enabled: bool,
    ) -> Self {
        Self {
            config: None,
            cpu_limit: None,
            cpu_request: None,
            dag_bucket_ref: None,
            egress: None,
            memory_limit: None,
            memory_request: None,
            postgres_ref: None,
            runtime_image: None,
            sleep_mode,
            status,
            task_quota_max_pods: None,
            triggerer_enabled,
            extra: serde_json::Map::new(),
        }
    }
}
