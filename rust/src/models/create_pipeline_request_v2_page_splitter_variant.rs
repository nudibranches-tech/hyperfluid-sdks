// this file is @generated
use serde::{Deserialize, Serialize};

use super::{metadata_storage_config::MetadataStorageConfig, pipeline_metadata::PipelineMetadata};

/// PageSplitter: splits OCR'd documents by page number
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2PageSplitterVariant {
    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2PageSplitterVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        source: MetadataStorageConfig,
    ) -> Self {
        Self {
            destination,
            pipeline,
            source,
            r#type: "page_splitter".into(),
            extra: serde_json::Map::new(),
        }
    }
}
