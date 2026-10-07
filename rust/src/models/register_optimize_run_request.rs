// this file is @generated
use serde::{Deserialize, Serialize};

/// The runner claiming a run before it starts working.
///
/// `run_id` is present for a manual trigger (the console created the row so the
/// UI could show it immediately) and absent for a scheduled one, where the row
/// is created here — which is why a cron run appears in the history at all.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct RegisterOptimizeRunRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub job_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_name: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub run_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trigger_source: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterOptimizeRunRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            job_name: None,
            namespace: None,
            pod_name: None,
            run_id: None,
            trigger_source: None,
            extra: serde_json::Map::new(),
        }
    }
}
