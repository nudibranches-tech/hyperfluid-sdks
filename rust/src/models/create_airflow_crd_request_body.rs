// this file is @generated
use super::{airflow_egress_request::AirflowEgressRequest, airflow_node_tier::AirflowNodeTier};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateAirflowCrdRequestBody {
    /// `airflow.cfg` overrides as `section.key` → value (rendered as
    /// `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth,
    /// execution API, database, remote logging, secrets backend — are refused
    /// with a 400 listing them.
    pub config: Option<Option<std::collections::HashMap<String, String>>>,

    /// Name of an existing bucket (in the Harbor namespace) to use for DAG
    /// delivery. When omitted, the operator provisions a dedicated HFBucket
    /// `{name}-airflow` (ADR-0021 §1).
    pub dag_bucket_ref: Option<Option<String>>,

    /// Optional description (DB-only, not stored in the CRD).
    pub description: Option<Option<String>>,

    pub egress: Option<Option<AirflowEgressRequest>>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    pub node_tier: Option<AirflowNodeTier>,

    /// Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    /// Airflow's metadata DB. When omitted, the operator provisions a dedicated
    /// `ManagedPostgreSQL`.
    pub postgres_ref: Option<Option<String>>,

    /// Override the platform Airflow runtime image. When omitted, the
    /// operator-default image is used.
    pub runtime_image: Option<Option<String>>,

    /// Sleep mode: scale all components to 0 (schedules stop firing).
    pub sleep_mode: Option<bool>,

    /// User-defined tags (DB-only, not stored in the CRD).
    pub tags: Option<Vec<String>>,

    /// `count/pods` ceiling for the environment's task namespace. Omitted or
    /// `0` leaves the platform default in charge (nothing is persisted).
    pub task_quota_max_pods: Option<Option<i32>>,

    /// Deferrable-operator (triggerer) support. Defaults to enabled
    /// (ADR-0019 §2).
    pub triggerer_enabled: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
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

    /// Sets `dag_bucket_ref`.
    #[must_use]
    pub fn dag_bucket_ref(mut self, dag_bucket_ref: impl Into<String>) -> Self {
        self.dag_bucket_ref = Some(Some(dag_bucket_ref.into()));
        self
    }

    /// Sends `dag_bucket_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_dag_bucket_ref(mut self) -> Self {
        self.dag_bucket_ref = Some(None);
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
        self.node_tier = Some(node_tier.into());
        self
    }

    /// Sets `postgres_ref`.
    #[must_use]
    pub fn postgres_ref(mut self, postgres_ref: impl Into<String>) -> Self {
        self.postgres_ref = Some(Some(postgres_ref.into()));
        self
    }

    /// Sends `postgres_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_postgres_ref(mut self) -> Self {
        self.postgres_ref = Some(None);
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
        self.sleep_mode = Some(sleep_mode.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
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
        self.triggerer_enabled = Some(triggerer_enabled.into());
        self
    }
}

impl crate::models::codec::Decode for CreateAirflowCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("config")?;
        let field_1 = fields.nullable("dag_bucket_ref")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.nullable("egress")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("node_tier")?;
        let field_6 = fields.nullable("postgres_ref")?;
        let field_7 = fields.nullable("runtime_image")?;
        let field_8 = fields.optional("sleep_mode")?;
        let field_9 = fields.optional("tags")?;
        let field_10 = fields.nullable("task_quota_max_pods")?;
        let field_11 = fields.optional("triggerer_enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            dag_bucket_ref: field_1,
            description: field_2,
            egress: field_3,
            name: field_4,
            node_tier: field_5,
            postgres_ref: field_6,
            runtime_image: field_7,
            sleep_mode: field_8,
            tags: field_9,
            task_quota_max_pods: field_10,
            triggerer_enabled: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateAirflowCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "dag_bucket_ref", &self.dag_bucket_ref)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "node_tier", &self.node_tier)?;
        crate::models::codec::put_some(out, "postgres_ref", &self.postgres_ref)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "sleep_mode", &self.sleep_mode)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "task_quota_max_pods", &self.task_quota_max_pods)?;
        crate::models::codec::put_some(out, "triggerer_enabled", &self.triggerer_enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateAirflowCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateAirflowCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
