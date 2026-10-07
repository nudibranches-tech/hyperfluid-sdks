// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    classification_config::ClassificationConfig, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata,
};

/// ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2ContextEnricherVariant {
    pub classification: ClassificationConfig,

    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2ContextEnricherVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classification: ClassificationConfig,
        destination: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        source: MetadataStorageConfig,
    ) -> Self {
        Self {
            classification,
            destination,
            pipeline,
            source,
            r#type: "context_enricher".into(),
            extra: serde_json::Map::new(),
        }
    }
}
