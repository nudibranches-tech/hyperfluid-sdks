// this file is @generated
use serde::{Deserialize, Serialize};

/// Request for AI classification.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AiClassifyRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Optional model name (defaults to org's configured model)
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model_name: Option<String>,

    /// List of fully qualified table names to classify
    pub table_fqdns: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassifyRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, table_fqdns: Vec<String>) -> Self {
        Self {
            data_dock_id,
            model_name: None,
            table_fqdns,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model_name`.
    #[must_use]
    pub fn model_name(mut self, model_name: impl Into<String>) -> Self {
        self.model_name = Some(model_name.into());
        self
    }
}
