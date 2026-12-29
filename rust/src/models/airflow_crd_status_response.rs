// this file is @generated
use super::{
    airflow_ui_permissions_response::AirflowUiPermissionsResponse,
    dags_refresh_response::DagsRefreshResponse, workload_egress_status::WorkloadEgressStatus,
};

/// Runtime state of an Airflow environment: its task namespace, its network mode, its public host.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowCrdStatusResponse {
    pub dag_bucket: Option<String>,

    pub dags_refresh: Option<DagsRefreshResponse>,

    pub egress: Option<WorkloadEgressStatus>,

    pub message: Option<String>,

    /// `ingress` or `httproute`.
    pub network_mode: Option<String>,

    /// `Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`.
    pub phase: String,

    /// Composed public hostname (`<label>.af.<base>`), identical in both
    /// network modes.
    pub public_host: Option<String>,

    pub service_account: Option<String>,

    /// `status.observedGeneration == metadata.generation`.
    pub spec_observed: bool,

    /// Dedicated namespace the environment's task pods run in.
    pub task_namespace: Option<String>,

    pub ui_permissions: Option<AirflowUiPermissionsResponse>,

    /// Public https URL of the UI; absent until the route is actually serving.
    pub web_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowCrdStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>, spec_observed: bool) -> Self {
        Self {
            dag_bucket: None,
            dags_refresh: None,
            egress: None,
            message: None,
            network_mode: None,
            phase: phase.into(),
            public_host: None,
            service_account: None,
            spec_observed,
            task_namespace: None,
            ui_permissions: None,
            web_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowCrdStatusResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("dag_bucket")?;
        let field_1 = fields.optional("dags_refresh")?;
        let field_2 = fields.optional("egress")?;
        let field_3 = fields.optional("message")?;
        let field_4 = fields.optional("network_mode")?;
        let field_5 = fields.required("phase")?;
        let field_6 = fields.optional("public_host")?;
        let field_7 = fields.optional("service_account")?;
        let field_8 = fields.required("spec_observed")?;
        let field_9 = fields.optional("task_namespace")?;
        let field_10 = fields.optional("ui_permissions")?;
        let field_11 = fields.optional("web_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            dag_bucket: field_0,
            dags_refresh: field_1,
            egress: field_2,
            message: field_3,
            network_mode: field_4,
            phase: field_5,
            public_host: field_6,
            service_account: field_7,
            spec_observed: field_8,
            task_namespace: field_9,
            ui_permissions: field_10,
            web_url: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowCrdStatusResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "dag_bucket", &self.dag_bucket)?;
        crate::models::codec::put_some(out, "dags_refresh", &self.dags_refresh)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "network_mode", &self.network_mode)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "public_host", &self.public_host)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        out.put("spec_observed", &self.spec_observed)?;
        crate::models::codec::put_some(out, "task_namespace", &self.task_namespace)?;
        crate::models::codec::put_some(out, "ui_permissions", &self.ui_permissions)?;
        crate::models::codec::put_some(out, "web_url", &self.web_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowCrdStatusResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowCrdStatusResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
