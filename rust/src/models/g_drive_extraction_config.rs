// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    g_drive_extraction_type::GDriveExtractionType, metadata_storage_config::MetadataStorageConfig,
    ocr_provider_config::OcrProviderConfig, secret_ref::SecretRef,
};

/// Optional extraction step appended after the Copy step in a GDrive pipeline
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct GDriveExtractionConfig {
    pub extraction_type: GDriveExtractionType,

    pub metadata_storage: MetadataStorageConfig,

    /// API key for Mistral OCR, as a literal. Required when `ocr_provider` is
    /// Mistral (the default) and `ocr_api_key_secret` is not set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_api_key: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_api_key_secret: Option<SecretRef>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_provider: Option<OcrProviderConfig>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GDriveExtractionConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        extraction_type: GDriveExtractionType,
        metadata_storage: MetadataStorageConfig,
    ) -> Self {
        Self {
            extraction_type,
            metadata_storage,
            ocr_api_key: None,
            ocr_api_key_secret: None,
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

    /// Sets `ocr_api_key_secret`.
    #[must_use]
    pub fn ocr_api_key_secret(mut self, ocr_api_key_secret: impl Into<SecretRef>) -> Self {
        self.ocr_api_key_secret = Some(ocr_api_key_secret.into());
        self
    }

    /// Sets `ocr_provider`.
    #[must_use]
    pub fn ocr_provider(mut self, ocr_provider: impl Into<OcrProviderConfig>) -> Self {
        self.ocr_provider = Some(ocr_provider.into());
        self
    }
}
