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

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.config = Some(Some(config.into()));
        self
    }

    /// Sends `config` as `null`, clearing it.
    #[must_use]
    pub fn clear_config(mut self) -> Self {
        self.config = Some(None);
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

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<AirflowEgressRequest>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `node_tier`.
    #[must_use]
    pub fn node_tier(mut self, node_tier: impl Into<AirflowNodeTier>) -> Self {
        self.node_tier = Some(Some(node_tier.into()));
        self
    }

    /// Sends `node_tier` as `null`, clearing it.
    #[must_use]
    pub fn clear_node_tier(mut self) -> Self {
        self.node_tier = Some(None);
        self
    }

    /// Sets `runtime_image`.
    #[must_use]
    pub fn runtime_image(mut self, runtime_image: impl Into<String>) -> Self {
        self.runtime_image = Some(Some(runtime_image.into()));
        self
    }

    /// Sends `runtime_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_runtime_image(mut self) -> Self {
        self.runtime_image = Some(None);
        self
    }

    /// Sets `sleep_mode`.
    #[must_use]
    pub fn sleep_mode(mut self, sleep_mode: impl Into<bool>) -> Self {
        self.sleep_mode = Some(Some(sleep_mode.into()));
        self
    }

    /// Sends `sleep_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_sleep_mode(mut self) -> Self {
        self.sleep_mode = Some(None);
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

    /// Sets `task_quota_max_pods`.
    #[must_use]
    pub fn task_quota_max_pods(mut self, task_quota_max_pods: impl Into<i32>) -> Self {
        self.task_quota_max_pods = Some(Some(task_quota_max_pods.into()));
        self
    }

    /// Sends `task_quota_max_pods` as `null`, clearing it.
    #[must_use]
    pub fn clear_task_quota_max_pods(mut self) -> Self {
        self.task_quota_max_pods = Some(None);
        self
    }

    /// Sets `triggerer_enabled`.
    #[must_use]
    pub fn triggerer_enabled(mut self, triggerer_enabled: impl Into<bool>) -> Self {
        self.triggerer_enabled = Some(Some(triggerer_enabled.into()));
        self
    }

    /// Sends `triggerer_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_triggerer_enabled(mut self) -> Self {
        self.triggerer_enabled = Some(None);
        self
    }
}
