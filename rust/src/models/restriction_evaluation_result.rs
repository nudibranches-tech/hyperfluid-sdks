// this file is @generated
use serde::{Deserialize, Serialize};

/// Result of evaluating a single contextual restriction.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct RestrictionEvaluationResult {
    /// Human-readable explanation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reason: Option<String>,

    pub restriction_id: uuid::Uuid,

    pub restriction_name: String,

    /// Whether the user satisfied the requirement.
    pub satisfied: bool,

    /// Whether the restriction was triggered (data matched selector).
    pub triggered: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestrictionEvaluationResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        restriction_id: uuid::Uuid,
        restriction_name: impl Into<String>,
        satisfied: bool,
        triggered: bool,
    ) -> Self {
        Self {
            reason: None,
            restriction_id,
            restriction_name: restriction_name.into(),
            satisfied,
            triggered,
            extra: serde_json::Map::new(),
        }
    }
}
