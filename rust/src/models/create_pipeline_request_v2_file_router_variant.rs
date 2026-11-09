// this file is @generated
use super::{
    destination_config::DestinationConfig, file_sorter_source_config::FileSorterSourceConfig,
    pipeline_metadata::PipelineMetadata,
};

/// FileRouter: S3-to-S3 routing based on labels
#[derive(Clone, Debug, PartialEq)]
pub struct CreatePipelineRequestV2FileRouterVariant {
    pub default_route: Option<Option<DestinationConfig>>,

    pub pipeline: PipelineMetadata,

    /// Routing rules: label -> list of destinations
    pub routing_rules: std::collections::HashMap<String, Vec<DestinationConfig>>,

    pub source: FileSorterSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2FileRouterVariant {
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
            r#type: "file_router".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_route`.
    #[must_use]
    pub fn default_route(mut self, default_route: impl Into<DestinationConfig>) -> Self {
        self.default_route = Some(Some(default_route.into()));
        self
    }

    /// Sends `default_route` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_route(mut self) -> Self {
        self.default_route = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreatePipelineRequestV2FileRouterVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("default_route")?;
        let field_1 = fields.required("pipeline")?;
        let field_2 = fields.required("routing_rules")?;
        let field_3 = fields.required("source")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_route: field_0,
            pipeline: field_1,
            routing_rules: field_2,
            source: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreatePipelineRequestV2FileRouterVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_route", &self.default_route)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("routing_rules", &self.routing_rules)?;
        out.put("source", &self.source)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreatePipelineRequestV2FileRouterVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreatePipelineRequestV2FileRouterVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
