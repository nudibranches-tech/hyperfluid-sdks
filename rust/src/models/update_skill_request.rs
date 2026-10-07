// this file is @generated
use serde::{Deserialize, Serialize};

/// Patch a skill. `name` is absent by design — it is immutable (it is the
/// ConfigMap key and half of the `<registry>--<skill>` identity agents resolve
/// skills by).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateSkillRequest {
    /// Replaces the body when present. Never cleared: a skill with no body is
    /// not a skill.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub content: Option<Option<String>>,

    /// Empty string clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSkillRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            content: None,
            description: None,
            extra: serde_json::Map::new(),
        }
    }
}
