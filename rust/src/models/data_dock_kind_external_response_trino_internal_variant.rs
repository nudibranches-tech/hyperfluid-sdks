// this file is @generated
use serde::{Deserialize, Serialize};

use super::trino_internal_config_response::TrinoInternalConfigResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockKindExternalResponseTrinoInternalVariant {
    pub content: TrinoInternalConfigResponse,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockKindExternalResponseTrinoInternalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: TrinoInternalConfigResponse) -> Self {
        Self {
            content,
            r#type: "TrinoInternal".into(),
            extra: serde_json::Map::new(),
        }
    }
}
