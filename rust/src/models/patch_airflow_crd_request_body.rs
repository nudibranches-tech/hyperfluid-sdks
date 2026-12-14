// this file is @generated
use super::{airflow_egress_request::AirflowEgressRequest, airflow_node_tier::AirflowNodeTier};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchAirflowCrdRequestBody {
    /// Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map
    /// clears them. Platform-owned keys are refused with a 400 listing them.
    pub config: Option<Option<std::collections::HashMap<String, String>>>,

    /// Optional description (DB-only, not stored in the CRD).
    pub description: Option<Option<String>>,

    pub egress: Option<Option<AirflowEgressRequest>>,

    /// The `generation` of the `GET .../crd` the egress form was filled from.
    /// With `egress`, the `PATCH` is refused with `409` (`fields:
    /// ["AIRFLOW_EGRESS_CHANGED"]`) when the environment's spec changed since,
    /// so a stale form never re-adds what someone else just removed. Ignored
    /// without `egress`; omitted = no check.
    pub egress_generation: Option<Option<i64>>,

    pub node_tier: Option<Option<AirflowNodeTier>>,

    /// Override the platform Airflow runtime image. Omitted = unchanged;
    /// `null` (or an empty string) clears the pin back to the platform default.
    pub runtime_image: Option<Option<String>>,

    /// Sleep mode: scale all components to 0.
    pub sleep_mode: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in the CRD).
    pub tags: Option<Option<Vec<String>>>,

    /// Replace the task namespace's `count/pods` ceiling. Omitted = unchanged;
    /// `0` clears it back to the platform default.
    pub task_quota_max_pods: Option<Option<i32>>,

    /// Deferrable-operator (triggerer) support.
    pub triggerer_enabled: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
            egress_generation: None,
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

    /// Sets `egress_generation`.
    #[must_use]
    pub fn egress_generation(mut self, egress_generation: impl Into<i64>) -> Self {
        self.egress_generation = Some(Some(egress_generation.into()));
        self
    }

    /// Sends `egress_generation` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress_generation(mut self) -> Self {
        self.egress_generation = Some(None);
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

impl crate::models::codec::Decode for PatchAirflowCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("config")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("egress")?;
        let field_3 = fields.nullable("egress_generation")?;
        let field_4 = fields.nullable("node_tier")?;
        let field_5 = fields.nullable("runtime_image")?;
        let field_6 = fields.nullable("sleep_mode")?;
        let field_7 = fields.nullable("tags")?;
        let field_8 = fields.nullable("task_quota_max_pods")?;
        let field_9 = fields.nullable("triggerer_enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            description: field_1,
            egress: field_2,
            egress_generation: field_3,
            node_tier: field_4,
            runtime_image: field_5,
            sleep_mode: field_6,
            tags: field_7,
            task_quota_max_pods: field_8,
            triggerer_enabled: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchAirflowCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "egress_generation", &self.egress_generation)?;
        crate::models::codec::put_some(out, "node_tier", &self.node_tier)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "sleep_mode", &self.sleep_mode)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "task_quota_max_pods", &self.task_quota_max_pods)?;
        crate::models::codec::put_some(out, "triggerer_enabled", &self.triggerer_enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchAirflowCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchAirflowCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
