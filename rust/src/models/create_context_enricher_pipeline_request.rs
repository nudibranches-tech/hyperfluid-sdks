// this file is @generated
use super::{
    classification_config::ClassificationConfig, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata,
};

/// Context Enricher pipeline request: enrich Iceberg table with L0/L1 abstracts via LLM.
/// Reads content (L2) from a source table, writes enriched rows (content + L0 + L1) to a destination table.
/// Enables lineage: object storage → OCR → ice_raw → hippocampe → ice_enriched
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateContextEnricherPipelineRequest {
    pub classification: ClassificationConfig,

    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for CreateContextEnricherPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("pipeline")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            destination: field_1,
            pipeline: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateContextEnricherPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classification", &self.classification)?;
        out.put("destination", &self.destination)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateContextEnricherPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateContextEnricherPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
