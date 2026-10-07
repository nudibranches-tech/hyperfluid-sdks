// this file is @generated
use serde::{Deserialize, Serialize};

use super::secret_ref::SecretRef;

/// Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct OcrProviderConfigLocalVariant {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub api_key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub api_key_secret: Option<SecretRef>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// When true, extract the embedded PDF text layer per page and skip OCR
    /// for pages that already have enough text. Opt-in; defaults to false.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub text_layer_fastpath: Option<bool>,

    pub r#type: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OcrProviderConfigLocalVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(url: impl Into<String>) -> Self {
        Self {
            api_key: None,
            api_key_secret: None,
            model: None,
            text_layer_fastpath: None,
            r#type: "local".into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}
