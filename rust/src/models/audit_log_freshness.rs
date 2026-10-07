// this file is @generated
use serde::{Deserialize, Serialize};

/// How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
/// advances one watermark for every tenant.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuditLogFreshness {
    /// Every decision ingested up to this instant has been rolled up into the durable log;
    /// `None` until the first rollup has run (or with no audit warehouse configured).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub complete_as_of: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogFreshness {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            complete_as_of: None,
            extra: serde_json::Map::new(),
        }
    }
}
