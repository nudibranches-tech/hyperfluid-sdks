// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecurityPolicyValueStringListVariant {
    pub r#type: String,

    pub value: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecurityPolicyValueStringListVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(value: Vec<String>) -> Self {
        Self {
            r#type: "string_list".into(),
            value,
            extra: serde_json::Map::new(),
        }
    }
}
