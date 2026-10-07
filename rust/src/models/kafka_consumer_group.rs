// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct KafkaConsumerGroup {
    pub group_id: String,

    pub members: i32,

    pub state: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub topics: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroup {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(group_id: impl Into<String>, members: i32, state: impl Into<String>) -> Self {
        Self {
            group_id: group_id.into(),
            members,
            state: state.into(),
            topics: None,
            extra: serde_json::Map::new(),
        }
    }
}
