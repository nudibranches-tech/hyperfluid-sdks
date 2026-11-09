// this file is @generated
use super::{
    destination_config::DestinationConfig, file_sorter_source_config::FileSorterSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// FileRouter pipeline request
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateFileRouterPipelineRequest {
    pub default_route: Option<DestinationConfig>,

    pub pipeline: PipelineMetadata,

    /// Routing rules: label -> list of destinations
    pub routing_rules: std::collections::HashMap<String, Vec<DestinationConfig>>,

    pub source: FileSorterSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFileRouterPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        pipeline: PipelineMetadata,
        routing_rules: std::collections::HashMap<String, Vec<DestinationConfig>>,
        source: impl Into<FileSorterSourceConfig>,
    ) -> Self {
        Self {
            default_route: None,
            pipeline,
            routing_rules,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateFileRouterPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("default_route")?;
        let field_1 = fields.required("pipeline")?;
        let field_2 = fields.required("routing_rules")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_route: field_0,
            pipeline: field_1,
            routing_rules: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateFileRouterPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_route", &self.default_route)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("routing_rules", &self.routing_rules)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateFileRouterPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateFileRouterPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
