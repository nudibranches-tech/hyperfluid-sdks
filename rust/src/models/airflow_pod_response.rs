// this file is @generated

/// One pod of an Airflow environment — a platform component in the Harbor
/// namespace, or a KubernetesExecutor task pod in the environment's task
/// namespace.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowPodResponse {
    /// `api-server` | `scheduler` | `dag-processor` | `triggerer` |
    /// `db-migrate` | `task`.
    pub component: String,

    pub name: String,

    /// Namespace the pod runs in (components: the Harbor workload namespace;
    /// tasks: the environment's task namespace).
    pub namespace: String,

    /// Pod phase, or `Terminating` while a deletion is pending.
    pub phase: String,

    pub ready: bool,

    pub restarts: i32,

    pub started_at: Option<String>,

    /// Why a non-ready pod is unhealthy — `"<reason>: <message>"` (e.g.
    /// `CrashLoopBackOff: back-off 5m0s restarting failed container…`). `None`
    /// when ready.
    pub status_detail: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowPodResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        component: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        phase: impl Into<String>,
        ready: bool,
        restarts: i32,
    ) -> Self {
        Self {
            component: component.into(),
            name: name.into(),
            namespace: namespace.into(),
            phase: phase.into(),
            ready,
            restarts,
            started_at: None,
            status_detail: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowPodResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("component")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("namespace")?;
        let field_3 = fields.required("phase")?;
        let field_4 = fields.required("ready")?;
        let field_5 = fields.required("restarts")?;
        let field_6 = fields.optional("started_at")?;
        let field_7 = fields.optional("status_detail")?;
        let rest = fields.rest()?;
        Ok(Self {
            component: field_0,
            name: field_1,
            namespace: field_2,
            phase: field_3,
            ready: field_4,
            restarts: field_5,
            started_at: field_6,
            status_detail: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowPodResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("component", &self.component)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        out.put("phase", &self.phase)?;
        out.put("ready", &self.ready)?;
        out.put("restarts", &self.restarts)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "status_detail", &self.status_detail)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowPodResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowPodResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
