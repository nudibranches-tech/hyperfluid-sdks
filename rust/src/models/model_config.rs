// this file is @generated
use serde::{Deserialize, Serialize};

/// Extra configuration for the model serving instance.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelConfig {
    /// Extra CLI arguments passed to the runtime
    #[serde(rename = "extraArgs", skip_serializing_if = "Option::is_none")]
    pub extra_args: Option<Vec<String>>,

    /// Maximum model context length (vLLM --max-model-len)
    #[serde(rename = "maxModelLen", skip_serializing_if = "Option::is_none")]
    pub max_model_len: Option<i32>,

    /// Served model name override
    #[serde(rename = "servedModelName", skip_serializing_if = "Option::is_none")]
    pub served_model_name: Option<String>,

    /// Custom storage URI (e.g. s3:// or pvc://)
    #[serde(rename = "storageUri", skip_serializing_if = "Option::is_none")]
    pub storage_uri: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            extra_args: None,
            max_model_len: None,
            served_model_name: None,
            storage_uri: None,
            extra: serde_json::Map::new(),
        }
    }
}
