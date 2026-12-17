// this file is @generated
use super::{
    pipeline_edit_limit::PipelineEditLimit, pipeline_edit_scope::PipelineEditScope,
    pipeline_type::PipelineType, update_pipeline_config_request::UpdatePipelineConfigRequest,
};

/// The settings of an existing pipeline, rebuilt from its stored definition
/// for an edit form. Credentials come back as secret references only: a key
/// stored inline is never returned, its field is listed in
/// `literal_credentials` instead and an edit that leaves it blank keeps it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineEditableConfig {
    pub config: UpdatePipelineConfigRequest,

    pub limit: Option<PipelineEditLimit>,

    /// Dotted paths of the credentials stored inline, e.g.
    /// `classification.api_key`.
    pub literal_credentials: Vec<String>,

    pub max_duration_minutes: Option<i32>,

    pub name: String,

    pub pipeline_id: uuid::Uuid,

    pub pipeline_type: PipelineType,

    /// Current cron expression or `"one_off"`.
    pub schedule: String,

    pub scope: PipelineEditScope,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineEditableConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: impl Into<UpdatePipelineConfigRequest>,
        literal_credentials: Vec<String>,
        name: impl Into<String>,
        pipeline_id: uuid::Uuid,
        pipeline_type: impl Into<PipelineType>,
        schedule: impl Into<String>,
        scope: impl Into<PipelineEditScope>,
    ) -> Self {
        Self {
            config: config.into(),
            limit: None,
            literal_credentials,
            max_duration_minutes: None,
            name: name.into(),
            pipeline_id,
            pipeline_type: pipeline_type.into(),
            schedule: schedule.into(),
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineEditableConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.optional("limit")?;
        let field_2 = fields.required("literal_credentials")?;
        let field_3 = fields.optional("max_duration_minutes")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("pipeline_id")?;
        let field_6 = fields.required("pipeline_type")?;
        let field_7 = fields.required("schedule")?;
        let field_8 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            limit: field_1,
            literal_credentials: field_2,
            max_duration_minutes: field_3,
            name: field_4,
            pipeline_id: field_5,
            pipeline_type: field_6,
            schedule: field_7,
            scope: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineEditableConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "limit", &self.limit)?;
        out.put("literal_credentials", &self.literal_credentials)?;
        crate::models::codec::put_some(out, "max_duration_minutes", &self.max_duration_minutes)?;
        out.put("name", &self.name)?;
        out.put("pipeline_id", &self.pipeline_id)?;
        out.put("pipeline_type", &self.pipeline_type)?;
        out.put("schedule", &self.schedule)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineEditableConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineEditableConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
