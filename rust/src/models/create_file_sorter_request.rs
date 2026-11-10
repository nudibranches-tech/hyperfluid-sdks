// this file is @generated
use super::{
    classification_config::ClassificationConfig,
    file_sorter_destination_config::FileSorterDestinationConfig,
    file_sorter_routing_config::FileSorterRoutingConfig,
    file_sorter_source_config::FileSorterSourceConfig,
    metadata_storage_config::MetadataStorageConfig, pipeline_metadata::PipelineMetadata,
};

/// FileSorter pipeline request with semantic groupings
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateFileSorterRequest {
    pub classification: ClassificationConfig,

    pub destination: FileSorterDestinationConfig,

    pub metadata_storage: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub routing: FileSorterRoutingConfig,

    pub source: FileSorterSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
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
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            classification,
            destination,
            metadata_storage,
            pipeline,
            routing,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateFileSorterRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("classification")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("metadata_storage")?;
        let field_3 = fields.required("pipeline")?;
        let field_4 = fields.required("routing")?;
        let field_5 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            classification: field_0,
            destination: field_1,
            metadata_storage: field_2,
            pipeline: field_3,
            routing: field_4,
            source: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateFileSorterRequest {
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
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateFileSorterRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateFileSorterRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
