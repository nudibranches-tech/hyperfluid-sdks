// this file is @generated
use serde::{Deserialize, Serialize};

/// A GPU consumer on a node. Attribution (workload name, namespace, org) is
/// present only when the caller may see it; otherwise `redacted` is `true` and
/// the identifying fields are `null` — the UI renders "in use by another
/// tenant". The `gpu_count` is always present so allocation totals balance.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GpuConsumerView {
    /// GPUs this consumer holds on the node.
    pub gpu_count: i32,

    /// Consumer namespace — `null` when redacted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub namespace: Option<String>,

    /// Owning organization id — `null` when redacted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<String>,

    /// Owner kind (InferenceService | ModelServing | DevWorkstation |
    /// Deployment | Pod) — `null` when redacted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner_kind: Option<String>,

    /// Owner workload name — `null` when redacted.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub owner_name: Option<String>,

    /// `true` when this consumer belongs to another tenant and its attribution
    /// has been redacted.
    pub redacted: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuConsumerView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(gpu_count: i32, redacted: bool) -> Self {
        Self {
            gpu_count,
            namespace: None,
            organization_id: None,
            owner_kind: None,
            owner_name: None,
            redacted,
            extra: serde_json::Map::new(),
        }
    }
}
