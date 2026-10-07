// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_internal_config::TrinoInternalConfig;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockRequestKindTrinoInternalVariant {
    pub content: TrinoInternalConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockRequestKindTrinoInternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: TrinoInternalConfig) -> Self {
        Self {
            content,
            r#type: "TrinoInternal".into(),
            extra: serde_json::Map::new(),
        }
    }
}
