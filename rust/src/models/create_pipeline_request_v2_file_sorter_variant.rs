// this file is @generated
use super::{
    classification_config::ClassificationConfig,
    file_sorter_destination_config::FileSorterDestinationConfig,
    file_sorter_routing_config::FileSorterRoutingConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, pipeline_metadata::PipelineMetadata,
};

/// FileSorter: PDF OCR + Classification + Routing
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2FileSorterVariant {
    pub classification: ClassificationConfig,

    pub destination: FileSorterDestinationConfig,

    pub metadata_storage: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub routing: FileSorterRoutingConfig,

    pub source: FileSorterSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2FileSorterVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        classification: ClassificationConfig,
        destination: FileSorterDestinationConfig,
        metadata_storage: MetadataStorageConfig,
        pipeline: PipelineMetadata,
        routing: FileSorterRoutingConfig,
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            classification,
            destination,
            metadata_storage,
            pipeline,
            routing,
            source: source.into(),
            r#type: "file_sorter".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreatePipelineRequestV2FileSorterVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("metadata_storage")?;
        let field_3 = fields.required("pipeline")?;
        let field_4 = fields.required("routing")?;
        let field_5 = fields.required("source")?;
        let field_6 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            destination: field_1,
            metadata_storage: field_2,
            pipeline: field_3,
            routing: field_4,
            source: field_5,
            r#type: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2FileSorterVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("classification", &self.classification)?;
        out.put("destination", &self.destination)?;
        out.put("metadata_storage", &self.metadata_storage)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("routing", &self.routing)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2FileSorterVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2FileSorterVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
