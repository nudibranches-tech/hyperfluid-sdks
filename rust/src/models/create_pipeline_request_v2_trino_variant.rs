// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    classification_config::ClassificationConfig, file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, ocr_provider_config::OcrProviderConfig,
    pipeline_metadata::PipelineMetadata, pipeline_type::PipelineType,
};

/// Trino-based pipelines: Markitdown, HephaistosPdfeed, Labelizer
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2TrinoVariant {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub classification: Option<ClassificationConfig>,

    pub metadata_storage: MetadataStorageConfig,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ocr_provider: Option<OcrProviderConfig>,

    pub pipeline: PipelineMetadata,

    pub pipeline_type: PipelineType,

    pub source: FileSorterSourceConfig,

    /// When true, adds a PageSplitter step after OCR to split documents by page markers.
    /// The split pages are written to a table named `{table_name}_split_pages` in the same schema.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_by_page: Option<bool>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2TrinoVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        metadata_storage: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        pipeline_type: PipelineType,
        source: FileSorterSourceConfig,
    ) -> Self {
        Self {
            classification: None,
            metadata_storage,
            ocr_provider: None,
            pipeline,
            pipeline_type,
            source,
            split_by_page: None,
            r#type: "trino".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `classification`.
    #[must_use]
    pub fn classification(mut self, classification: impl Into<ClassificationConfig>) -> Self {
        self.classification = Some(classification.into());
        self
    }

    /// Sets `ocr_provider`.
    #[must_use]
    pub fn ocr_provider(mut self, ocr_provider: impl Into<OcrProviderConfig>) -> Self {
        self.ocr_provider = Some(ocr_provider.into());
        self
    }

    /// Sets `split_by_page`.
    #[must_use]
    pub fn split_by_page(mut self, split_by_page: impl Into<bool>) -> Self {
        self.split_by_page = Some(split_by_page.into());
        self
    }
}
