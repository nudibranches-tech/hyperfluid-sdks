// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    classification_config::ClassificationConfig,
    file_sorter_destination_config::FileSorterDestinationConfig,
    file_sorter_routing_config::FileSorterRoutingConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, pipeline_metadata::PipelineMetadata,
};

/// FileSorter pipeline request with semantic groupings
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateFileSorterRequest {
    pub classification: ClassificationConfig,

    pub destination: FileSorterDestinationConfig,

    pub metadata_storage: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub routing: FileSorterRoutingConfig,

    pub source: FileSorterSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFileSorterRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classification: ClassificationConfig,
        destination: FileSorterDestinationConfig,
        metadata_storage: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        routing: FileSorterRoutingConfig,
        source: FileSorterSourceConfig,
    ) -> Self {
        Self {
            classification,
            destination,
            metadata_storage,
            pipeline,
            routing,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
