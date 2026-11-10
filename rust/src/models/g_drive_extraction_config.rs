// this file is @generated
use super::{
    g_drive_extraction_type::GDriveExtractionType, metadata_storage_config::MetadataStorageConfig,
    ocr_provider_config::OcrProviderConfig, secret_ref::SecretRef,
};

/// Optional extraction step appended after the Copy step in a GDrive pipeline
#[derive(Clone, Debug, PartialEq)]
pub struct GDriveExtractionConfig {
    pub extraction_type: GDriveExtractionType,

    pub metadata_storage: MetadataStorageConfig,

    /// API key for Mistral OCR, as a literal. Required when `ocr_provider` is
    /// Mistral (the default) and `ocr_api_key_secret` is not set.
    pub ocr_api_key: Option<String>,

    pub ocr_api_key_secret: Option<SecretRef>,

    pub ocr_provider: Option<OcrProviderConfig>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GDriveExtractionConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        extraction_type: impl Into<GDriveExtractionType>,
        metadata_storage: MetadataStorageConfig,
    ) -> Self {
        Self {
            extraction_type: extraction_type.into(),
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

impl crate::models::codec::Decode for GDriveExtractionConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("extraction_type")?;
        let field_1 = fields.required("metadata_storage")?;
        let field_2 = fields.optional("ocr_api_key")?;
        let field_3 = fields.optional("ocr_api_key_secret")?;
        let field_4 = fields.optional("ocr_provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            extraction_type: field_0,
            metadata_storage: field_1,
            ocr_api_key: field_2,
            ocr_api_key_secret: field_3,
            ocr_provider: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GDriveExtractionConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("extraction_type", &self.extraction_type)?;
        out.put("metadata_storage", &self.metadata_storage)?;
        crate::models::codec::put_some(out, "ocr_api_key", &self.ocr_api_key)?;
        crate::models::codec::put_some(out, "ocr_api_key_secret", &self.ocr_api_key_secret)?;
        crate::models::codec::put_some(out, "ocr_provider", &self.ocr_provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GDriveExtractionConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GDriveExtractionConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
