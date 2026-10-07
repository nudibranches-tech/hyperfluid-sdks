// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    copy_destination_config::CopyDestinationConfig, copy_source_config::CopySourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// Copy: Import API source → S3 destination
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2CopyVariant {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopySourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2CopyVariant {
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
            r#type: "copy".into(),
            extra: serde_json::Map::new(),
        }
    }
}
