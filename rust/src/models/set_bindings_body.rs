// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetBindingsBody {
    /// Channels that receive this signal. Empty = every enabled channel.
    pub channel_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBindingsBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(channel_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            channel_ids,
            extra: serde_json::Map::new(),
        }
    }
}
