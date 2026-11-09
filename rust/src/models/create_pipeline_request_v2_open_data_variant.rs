// this file is @generated
use super::{
    metadata_storage_config::MetadataStorageConfig, open_data_source_config::OpenDataSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// OpenData: download open data CSV and load into Iceberg table
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2OpenDataVariant {
    pub destination: MetadataStorageConfig,

    pub pipeline: PipelineMetadata,

    pub source: OpenDataSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for CreatePipelineRequestV2OpenDataVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.required("pipeline")?;
        let field_2 = fields.required("source")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            pipeline: field_1,
            source: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2OpenDataVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2OpenDataVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2OpenDataVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
