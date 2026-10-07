// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    copy_destination_config::CopyDestinationConfig, copy_s3_source_config::CopyS3SourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// S3-to-S3 copy pipeline request
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateS3CopyPipelineRequest {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopyS3SourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateS3CopyPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: CopyDestinationConfig,
        pipeline: PipelineMetadata,
        source: CopyS3SourceConfig,
    ) -> Self {
        Self {
            destination,
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
