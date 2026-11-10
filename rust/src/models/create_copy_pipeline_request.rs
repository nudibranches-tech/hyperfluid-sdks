// this file is @generated
use super::{
    copy_destination_config::CopyDestinationConfig, copy_source_config::CopySourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// Copy pipeline request: Import API source → S3 destination
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateCopyPipelineRequest {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopySourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateCopyPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<CopyDestinationConfig>,
        pipeline: PipelineMetadata,
        source: CopySourceConfig,
    ) -> Self {
        Self {
            destination: destination.into(),
            pipeline,
            source,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateCopyPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("destination")?;
        let field_1 = fields.required("pipeline")?;
        let field_2 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            destination: field_0,
            pipeline: field_1,
            source: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateCopyPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("destination", &self.destination)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateCopyPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateCopyPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
