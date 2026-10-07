// this file is @generated
use serde::{Deserialize, Serialize};

use super::{airflow_egress_request::AirflowEgressRequest, airflow_node_tier::AirflowNodeTier};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct PatchAirflowCrdRequestBody {
    /// Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map
    /// clears them. Platform-owned keys are refused with a 400 listing them.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub config: Option<Option<std::collections::HashMap<String, String>>>,

    /// Optional description (DB-only, not stored in the CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub egress: Option<Option<AirflowEgressRequest>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub node_tier: Option<Option<AirflowNodeTier>>,

    /// Override the platform Airflow runtime image. Omitted = unchanged;
    /// `null` (or an empty string) clears the pin back to the platform default.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub runtime_image: Option<Option<String>>,

    /// Sleep mode: scale all components to 0.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub sleep_mode: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in the CRD).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tags: Option<Option<Vec<String>>>,

    /// Replace the task namespace's `count/pods` ceiling. Omitted = unchanged;
    /// `0` clears it back to the platform default.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub task_quota_max_pods: Option<Option<i32>>,

    /// Deferrable-operator (triggerer) support.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub triggerer_enabled: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchAirflowCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            config: None,
            description: None,
            egress: None,
            node_tier: None,
            runtime_image: None,
            sleep_mode: None,
            tags: None,
            task_quota_max_pods: None,
            triggerer_enabled: None,
            extra: serde_json::Map::new(),
        }
    }
}
