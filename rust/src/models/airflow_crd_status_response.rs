// this file is @generated
use super::{
    airflow_ui_permissions_response::AirflowUiPermissionsResponse,
    dags_refresh_response::DagsRefreshResponse,
    external_egress_path_response::ExternalEgressPathResponse,
};

/// Operator-owned runtime state read straight off the `Airflow` CR status —
/// the fields the console DB does not cache (task namespace, network mode,
/// public host) travel through here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowCrdStatusResponse {
    pub dag_bucket: Option<String>,

    pub dags_refresh: Option<DagsRefreshResponse>,

    /// The network paths of the environment's custom egress hosts, as the
    /// operator last rendered them (`status.externalEgress`). Empty when there
    /// is none.
    ///
    /// Not `required` in the schema: a client generated from this spec must
    /// still decode the body of a console that predates the field. Absent
    /// means empty.
    pub external_egress: Option<Vec<ExternalEgressPathResponse>>,

    /// Whether `external_egress` was planned from the spec as it is now (C31):
    /// `false` only for an environment with host entries (in the spec or
    /// published) whose `status.externalEgressGeneration` is absent or differs
    /// from `metadata.generation`. While `false`, every spec entry reads
    /// pending, and a published entry the spec no longer carries may still be
    /// open (an operator that does not plan host entries, or has not yet).
    ///
    /// Not `required` in the schema, like `external_egress`; absent means
    /// current.
    pub external_egress_current: Option<bool>,

    pub message: Option<String>,

    /// `ingress` or `httproute`.
    pub network_mode: Option<String>,

    /// `Pending` | `Provisioning` | `Running` | `Sleeping` | `Error` | `Unknown`.
    pub phase: String,

    /// Composed public hostname (`<label>.af.<base>`), identical in both
    /// network modes.
    pub public_host: Option<String>,

    pub service_account: Option<String>,

    /// `status.observedGeneration == metadata.generation`. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and a `waitReady`-style poller cannot tell
    /// a pre-patch read of `phase`/`message` from a converged one — mirrors
    /// `AirflowConnectionResponse::spec_observed` for the same reason.
    pub spec_observed: bool,

    /// Dedicated namespace the environment's task pods run in.
    pub task_namespace: Option<String>,

    pub ui_permissions: Option<AirflowUiPermissionsResponse>,

    /// Names from `egress.allowlists` the operator's last reconcile could not
    /// resolve to an `EgressAllowlist` of this Harbor. Empty is the healthy
    /// case; a name here reaches the task policy as nothing at all.
    pub unresolved_allowlists: Vec<String>,

    /// Public https URL of the UI; absent until the route is actually serving.
    pub web_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowCrdStatusResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        phase: impl Into<String>,
        spec_observed: bool,
        unresolved_allowlists: Vec<String>,
    ) -> Self {
        Self {
            dag_bucket: None,
            dags_refresh: None,
            external_egress: None,
            external_egress_current: None,
            message: None,
            network_mode: None,
            phase: phase.into(),
            public_host: None,
            service_account: None,
            spec_observed,
            task_namespace: None,
            ui_permissions: None,
            unresolved_allowlists,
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
        let field_2 = fields.optional("external_egress")?;
        let field_3 = fields.optional("external_egress_current")?;
        let field_4 = fields.optional("message")?;
        let field_5 = fields.optional("network_mode")?;
        let field_6 = fields.required("phase")?;
        let field_7 = fields.optional("public_host")?;
        let field_8 = fields.optional("service_account")?;
        let field_9 = fields.required("spec_observed")?;
        let field_10 = fields.optional("task_namespace")?;
        let field_11 = fields.optional("ui_permissions")?;
        let field_12 = fields.required("unresolved_allowlists")?;
        let field_13 = fields.optional("web_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            dag_bucket: field_0,
            dags_refresh: field_1,
            external_egress: field_2,
            external_egress_current: field_3,
            message: field_4,
            network_mode: field_5,
            phase: field_6,
            public_host: field_7,
            service_account: field_8,
            spec_observed: field_9,
            task_namespace: field_10,
            ui_permissions: field_11,
            unresolved_allowlists: field_12,
            web_url: field_13,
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
        crate::models::codec::put_some(out, "external_egress", &self.external_egress)?;
        crate::models::codec::put_some(
            out,
            "external_egress_current",
            &self.external_egress_current,
        )?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "network_mode", &self.network_mode)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "public_host", &self.public_host)?;
        crate::models::codec::put_some(out, "service_account", &self.service_account)?;
        out.put("spec_observed", &self.spec_observed)?;
        crate::models::codec::put_some(out, "task_namespace", &self.task_namespace)?;
        crate::models::codec::put_some(out, "ui_permissions", &self.ui_permissions)?;
        out.put("unresolved_allowlists", &self.unresolved_allowlists)?;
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
