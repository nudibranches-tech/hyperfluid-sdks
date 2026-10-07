// this file is @generated
use serde::{Deserialize, Serialize};

use super::{airflow_egress_request::AirflowEgressRequest, airflow_node_tier::AirflowNodeTier};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateAirflowCrdRequestBody {
    /// `airflow.cfg` overrides as `section.key` → value (rendered as
    /// `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth,
    /// execution API, database, remote logging, secrets backend — are refused
    /// with a 400 listing them.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub config: Option<std::collections::HashMap<String, String>>,

    /// Name of an existing bucket (in the Harbor namespace) to use for DAG
    /// delivery. When omitted, the operator provisions a dedicated HFBucket
    /// `{name}-airflow` (ADR-0021 §1).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub dag_bucket_ref: Option<String>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub egress: Option<AirflowEgressRequest>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub node_tier: Option<AirflowNodeTier>,

    /// Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    /// Airflow's metadata DB. When omitted, the operator provisions a dedicated
    /// `ManagedPostgreSQL`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub postgres_ref: Option<String>,

    /// Override the platform Airflow runtime image. When omitted, the
    /// operator-default image is used.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub runtime_image: Option<String>,

    /// Sleep mode: scale all components to 0 (schedules stop firing).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sleep_mode: Option<bool>,

    /// User-defined tags (DB-only, not stored in the CRD).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tags: Option<Vec<String>>,

    /// `count/pods` ceiling for the environment's task namespace. Omitted or
    /// `0` leaves the platform default in charge (nothing is persisted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub task_quota_max_pods: Option<i32>,

    /// Deferrable-operator (triggerer) support. Defaults to enabled
    /// (ADR-0019 §2).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub triggerer_enabled: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAirflowCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            config: None,
            dag_bucket_ref: None,
            description: None,
            egress: None,
            name: name.into(),
            node_tier: None,
            postgres_ref: None,
            runtime_image: None,
            sleep_mode: None,
            tags: None,
            task_quota_max_pods: None,
            triggerer_enabled: None,
            extra: serde_json::Map::new(),
        }
    }
}
