// this file is @generated
use serde::{Deserialize, Serialize};

/// Generic Kubernetes-style condition surfaced to the console UI.
///
/// Mirrors the shape used on `OrgStorageStatus.conditions` and
/// `HarborStorageBindingStatus.conditions`. The CRD-side enums for
/// `type_` are flattened to plain strings (the variant names) so the
/// frontend can render unknown future condition types without a code
/// update.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ConditionView {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_transition_time: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub message: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    /// "True" | "False" | "Unknown".
    pub status: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConditionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<String>, r#type: impl Into<String>) -> Self {
        Self {
            last_transition_time: None,
            message: None,
            reason: None,
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
