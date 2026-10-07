// this file is @generated
use serde::{Deserialize, Serialize};

/// Use Mistral OCR API (api_key from ClassificationConfig.api_key)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OcrProviderConfigMistralVariant {
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OcrProviderConfigMistralVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            r#type: "mistral".into(),
            extra: serde_json::Map::new(),
        }
    }
}

/// Sets `type` to `mistral`.
impl Default for OcrProviderConfigMistralVariant {
    fn default() -> Self {
        Self {
            r#type: "mistral".into(),
            extra: serde_json::Map::new(),
        }
    }
}
