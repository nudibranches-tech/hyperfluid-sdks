// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    copy_destination_config::CopyDestinationConfig, copy_source_config::CopySourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// Copy pipeline request: Import API source → S3 destination
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateCopyPipelineRequest {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopySourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateCopyPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: CopyDestinationConfig,
        pipeline: PipelineMetadata,
        source: CopySourceConfig,
    ) -> Self {
        Self {
            destination,
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
