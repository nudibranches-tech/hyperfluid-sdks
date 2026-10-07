// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    copy_destination_config::CopyDestinationConfig, copy_s3_source_config::CopyS3SourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// S3Copy: S3 source → S3 destination
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2s3CopyVariant {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopyS3SourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2s3CopyVariant {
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
            r#type: "s3_copy".into(),
            extra: serde_json::Map::new(),
        }
    }
}
