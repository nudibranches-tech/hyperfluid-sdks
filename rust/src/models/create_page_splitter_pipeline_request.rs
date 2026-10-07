// this file is @generated
use serde::{Deserialize, Serialize};

use super::{metadata_storage_config::MetadataStorageConfig, pipeline_metadata::PipelineMetadata};

/// PageSplitter pipeline request: splits OCR'd documents by page markers
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreatePageSplitterPipelineRequest {
    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePageSplitterPipelineRequest {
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
            extra: serde_json::Map::new(),
        }
    }
}
