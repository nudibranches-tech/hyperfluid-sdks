// this file is @generated
use serde::{Deserialize, Serialize};

/// One pod of an Airflow environment — a platform component in the Harbor
/// namespace, or a KubernetesExecutor task pod in the environment's task
/// namespace.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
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

    #[serde(skip_serializing_if = "Option::is_none")]
    pub started_at: Option<String>,

    /// Why a non-ready pod is unhealthy — `"<reason>: <message>"` (e.g.
    /// `CrashLoopBackOff: back-off 5m0s restarting failed container…`). `None`
    /// when ready.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub status_detail: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
