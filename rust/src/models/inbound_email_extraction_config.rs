// this file is @generated
use super::{
    metadata_storage_config::MetadataStorageConfig, ocr_provider_config::OcrProviderConfig,
};

/// Optional extraction step appended after landing attachments to S3 in an inbound email pipeline
#[derive(Clone, Debug, PartialEq)]
pub struct InboundEmailExtractionConfig {
    pub metadata_storage: MetadataStorageConfig,

    /// API key for Mistral OCR. Required when ocr_provider is Mistral (the default).
    pub ocr_api_key: Option<String>,

    pub ocr_provider: Option<OcrProviderConfig>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for InboundEmailExtractionConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("metadata_storage")?;
        let field_1 = fields.optional("ocr_api_key")?;
        let field_2 = fields.optional("ocr_provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            metadata_storage: field_0,
            ocr_api_key: field_1,
            ocr_provider: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboundEmailExtractionConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("metadata_storage", &self.metadata_storage)?;
        crate::models::codec::put_some(out, "ocr_api_key", &self.ocr_api_key)?;
        crate::models::codec::put_some(out, "ocr_provider", &self.ocr_provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboundEmailExtractionConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboundEmailExtractionConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
