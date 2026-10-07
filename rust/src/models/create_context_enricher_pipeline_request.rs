// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    classification_config::ClassificationConfig, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata,
};

/// Context Enricher pipeline request: enrich Iceberg table with L0/L1 abstracts via LLM.
/// Reads content (L2) from a source table, writes enriched rows (content + L0 + L1) to a destination table.
/// Enables lineage: object storage → OCR → ice_raw → hippocampe → ice_enriched
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateContextEnricherPipelineRequest {
    pub classification: ClassificationConfig,

    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateContextEnricherPipelineRequest {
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
            extra: serde_json::Map::new(),
        }
    }
}
