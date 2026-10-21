// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    metadata_storage_config::MetadataStorageConfig, ocr_provider_config::OcrProviderConfig,
};

/// Optional extraction step appended after landing attachments to S3 in an inbound email pipeline
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct InboundEmailExtractionConfig {
    pub metadata_storage: MetadataStorageConfig,

    /// API key for Mistral OCR. Required when ocr_provider is Mistral (the default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_api_key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_provider: Option<OcrProviderConfig>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboundEmailExtractionConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(metadata_storage: MetadataStorageConfig) -> Self {
        Self {
            metadata_storage,
            ocr_api_key: None,
            ocr_provider: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ocr_api_key`.
    #[must_use]
    pub fn ocr_api_key(mut self, ocr_api_key: impl Into<String>) -> Self {
        self.ocr_api_key = Some(ocr_api_key.into());
        self
    }

    /// Sets `ocr_provider`.
    #[must_use]
    pub fn ocr_provider(mut self, ocr_provider: impl Into<OcrProviderConfig>) -> Self {
        self.ocr_provider = Some(ocr_provider.into());
        self
    }
}
