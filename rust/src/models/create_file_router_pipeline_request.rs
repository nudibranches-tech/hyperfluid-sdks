// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    destination_config::DestinationConfig, file_sorter_source_config::FileSorterSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// FileRouter pipeline request
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateFileRouterPipelineRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default_route: Option<DestinationConfig>,

    pub pipeline: PipelineMetadata,

    /// Routing rules: label -> list of destinations
    pub routing_rules: std::collections::HashMap<String, Vec<DestinationConfig>>,

    pub source: FileSorterSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFileRouterPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        pipeline: PipelineMetadata,
        routing_rules: std::collections::HashMap<String, Vec<DestinationConfig>>,
        source: FileSorterSourceConfig,
    ) -> Self {
        Self {
            default_route: None,
            pipeline,
            routing_rules,
            source,
            extra: serde_json::Map::new(),
        }
    }
}
