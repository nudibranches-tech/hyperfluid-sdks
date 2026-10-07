// this file is @generated
use serde::{Deserialize, Serialize};

use super::workload_kind::WorkloadKind;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RestartRow {
    pub container: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub exit_code: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub kind: WorkloadKind,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_termination_reason: Option<String>,

    pub name: String,

    pub namespace: String,

    pub pod: String,

    pub restart_count: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub restarts_1h: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub restarts_24h: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub waiting_reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestartRow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container: impl Into<String>,
        kind: WorkloadKind,
        name: impl Into<String>,
        namespace: impl Into<String>,
        pod: impl Into<String>,
        restart_count: i32,
    ) -> Self {
        Self {
            container: container.into(),
            exit_code: None,
            finished_at: None,
            kind,
            last_termination_reason: None,
            name: name.into(),
            namespace: namespace.into(),
            pod: pod.into(),
            restart_count,
            restarts_1h: None,
            restarts_24h: None,
            waiting_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}
