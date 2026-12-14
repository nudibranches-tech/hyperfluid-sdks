// this file is @generated
use super::{
    airflow_crd_status_response::AirflowCrdStatusResponse,
    airflow_egress_request::AirflowEgressRequest,
};

/// The live `Airflow` CRD spec (source of truth in K8s), including fields the
/// DB does not cache (`sleep_mode`, the raw `dag_source` reference, egress,
/// config overrides, task quota) plus the operator-owned `status`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowCrdSpecResponse {
    /// `airflow.cfg` overrides (`section.key` → value); `None` = none set.
    pub config: Option<std::collections::HashMap<String, String>>,

    pub cpu_limit: Option<String>,

    pub cpu_request: Option<String>,

    /// User-supplied bucket reference from `dag_source`, if any. `None` means
    /// either "not yet resolved" or "controller-provisioned" — the resolved
    /// name is available on the instance's `dag_bucket` (DB-cached status).
    pub dag_bucket_ref: Option<String>,

    pub egress: Option<AirflowEgressRequest>,

    /// The CR's `metadata.generation` this spec was read at. Send it back as
    /// `egress_generation` on an egress `PATCH` to have it refused with a
    /// `409` if the spec changed in between (C30).
    pub generation: Option<i64>,

    pub memory_limit: Option<String>,

    pub memory_request: Option<String>,

    pub postgres_ref: Option<String>,

    pub runtime_image: Option<String>,

    pub sleep_mode: bool,

    pub status: AirflowCrdStatusResponse,

    /// `count/pods` ceiling of the task namespace; `None` = platform default.
    pub task_quota_max_pods: Option<i32>,

    pub triggerer_enabled: bool,

    /// Properties this version of the SDK does not know, sent back as received.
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
            generation: None,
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

impl crate::models::codec::Decode for AirflowCrdSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.optional("cpu_limit")?;
        let field_2 = fields.optional("cpu_request")?;
        let field_3 = fields.optional("dag_bucket_ref")?;
        let field_4 = fields.optional("egress")?;
        let field_5 = fields.optional("generation")?;
        let field_6 = fields.optional("memory_limit")?;
        let field_7 = fields.optional("memory_request")?;
        let field_8 = fields.optional("postgres_ref")?;
        let field_9 = fields.optional("runtime_image")?;
        let field_10 = fields.required("sleep_mode")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.optional("task_quota_max_pods")?;
        let field_13 = fields.required("triggerer_enabled")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            cpu_limit: field_1,
            cpu_request: field_2,
            dag_bucket_ref: field_3,
            egress: field_4,
            generation: field_5,
            memory_limit: field_6,
            memory_request: field_7,
            postgres_ref: field_8,
            runtime_image: field_9,
            sleep_mode: field_10,
            status: field_11,
            task_quota_max_pods: field_12,
            triggerer_enabled: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowCrdSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "cpu_limit", &self.cpu_limit)?;
        crate::models::codec::put_some(out, "cpu_request", &self.cpu_request)?;
        crate::models::codec::put_some(out, "dag_bucket_ref", &self.dag_bucket_ref)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "generation", &self.generation)?;
        crate::models::codec::put_some(out, "memory_limit", &self.memory_limit)?;
        crate::models::codec::put_some(out, "memory_request", &self.memory_request)?;
        crate::models::codec::put_some(out, "postgres_ref", &self.postgres_ref)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        out.put("sleep_mode", &self.sleep_mode)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "task_quota_max_pods", &self.task_quota_max_pods)?;
        out.put("triggerer_enabled", &self.triggerer_enabled)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowCrdSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowCrdSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
