// this file is @generated
use serde::{Deserialize, Serialize};

/// One resource group.
///
/// `hard_concurrency_limit` and `max_queued` are required by Trino itself, so
/// they are required here rather than defaulted — a default would be a number
/// the platform invented and then froze into the user's configuration.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct TrinoResourceGroup {
    /// Queries this group may run at once.
    #[serde(rename = "hardConcurrencyLimit")]
    pub hard_concurrency_limit: i32,

    /// Queries that may wait. Beyond it, Trino rejects with
    /// `QUERY_QUEUE_FULL` rather than queueing further.
    #[serde(rename = "maxQueued")]
    pub max_queued: i32,

    /// Dotted path, e.g. `global` or `global.batch`.
    pub name: String,

    /// `fair`, `weighted`, `weighted_fair` or `query_priority`. Absent means
    /// Trino's own default.
    #[serde(rename = "schedulingPolicy", skip_serializing_if = "Option::is_none")]
    pub scheduling_policy: Option<String>,

    /// Share of cluster memory, as a percentage (`"50%"`) or an absolute size
    /// (`"10GB"`). Absent means Trino's own default.
    #[serde(rename = "softMemoryLimit", skip_serializing_if = "Option::is_none")]
    pub soft_memory_limit: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroup {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hard_concurrency_limit: i32, max_queued: i32, name: impl Into<String>) -> Self {
        Self {
            hard_concurrency_limit,
            max_queued,
            name: name.into(),
            scheduling_policy: None,
            soft_memory_limit: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scheduling_policy`.
    #[must_use]
    pub fn scheduling_policy(mut self, scheduling_policy: impl Into<String>) -> Self {
        self.scheduling_policy = Some(scheduling_policy.into());
        self
    }

    /// Sets `soft_memory_limit`.
    #[must_use]
    pub fn soft_memory_limit(mut self, soft_memory_limit: impl Into<String>) -> Self {
        self.soft_memory_limit = Some(soft_memory_limit.into());
        self
    }
}
