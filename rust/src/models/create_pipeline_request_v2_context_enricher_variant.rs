// this file is @generated
use super::{
    classification_config::ClassificationConfig, metadata_storage_config::MetadataStorageConfig,
    pipeline_metadata::PipelineMetadata,
};

/// ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2ContextEnricherVariant {
    pub classification: ClassificationConfig,

    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: MetadataStorageConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for CreatePipelineRequestV2ContextEnricherVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("pipeline")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            destination: field_1,
            pipeline: field_2,
            source: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2ContextEnricherVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classification", &self.classification)?;
        out.put("destination", &self.destination)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2ContextEnricherVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2ContextEnricherVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
