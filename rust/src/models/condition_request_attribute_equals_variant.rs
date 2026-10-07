// this file is @generated
use serde::{Deserialize, Serialize};

/// Applies only if the request context carries attribute `key` with `value`
/// among its values — attributes projected from the call's own payload at
/// decision time (e.g. a secret's `secret_type`, or one of its `tag`s).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ConditionRequestAttributeEqualsVariant {
    pub key: String,

    pub kind: String,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConditionRequestAttributeEqualsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, value: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            kind: "request_attribute_equals".into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
