// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    metadata_storage_config::MetadataStorageConfig, open_data_source_config::OpenDataSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// OpenData: download open data CSV and load into Iceberg table
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2OpenDataVariant {
    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: OpenDataSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2OpenDataVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        source: OpenDataSourceConfig,
    ) -> Self {
        Self {
            destination,
            pipeline,
            source,
            r#type: "open_data".into(),
            extra: serde_json::Map::new(),
        }
    }
}
