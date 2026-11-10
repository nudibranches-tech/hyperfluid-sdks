// this file is @generated
use super::{
    copy_destination_config::CopyDestinationConfig, copy_s3_source_config::CopyS3SourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// S3-to-S3 copy pipeline request
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateS3CopyPipelineRequest {
    pub destination: CopyDestinationConfig,

    pub pipeline: PipelineMetadata,

    pub source: CopyS3SourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateS3CopyPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<CopyDestinationConfig>,
        pipeline: PipelineMetadata,
        source: impl Into<CopyS3SourceConfig>,
    ) -> Self {
        Self {
            destination: destination.into(),
            pipeline,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateS3CopyPipelineRequest {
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

impl crate::models::codec::Encode for CreateS3CopyPipelineRequest {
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

impl serde::Serialize for CreateS3CopyPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateS3CopyPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
