// this file is @generated
use super::{
    ai_agent_widget_config::AiAgentWidgetConfig, ai_agent_widget_phase_dto::AiAgentWidgetPhaseDto,
    ai_agent_widget_script::AiAgentWidgetScript,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentWidgetResponse {
    pub config: Option<AiAgentWidgetConfig>,

    /// The question cap visitors get, with the default applied.
    pub effective_max_question_length: i32,

    pub enabled: bool,

    /// Why this agent cannot have a widget (a capability, no explicit tool list,
    /// general hfctl), when it cannot: enabling is refused with this message.
    pub ineligible_reason: Option<String>,

    pub phase: AiAgentWidgetPhaseDto,

    pub script: Option<AiAgentWidgetScript>,

    /// What the owner should know before exposing this agent to anonymous visitors:
    /// what it can read, its service account's rights, and a proxy configuration
    /// that makes every visitor share one rate limit. Never blocks on its own.
    pub warnings: Vec<String>,

    /// `wa_…`, the snippet's `data-agent`. Absent until the first enable.
    pub widget_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentWidgetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        effective_max_question_length: i32,
        enabled: bool,
        phase: impl Into<AiAgentWidgetPhaseDto>,
        warnings: Vec<String>,
    ) -> Self {
        Self {
            config: None,
            effective_max_question_length,
            enabled,
            ineligible_reason: None,
            phase: phase.into(),
            script: None,
            warnings,
            widget_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentWidgetResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.required("effective_max_question_length")?;
        let field_2 = fields.required("enabled")?;
        let field_3 = fields.optional("ineligible_reason")?;
        let field_4 = fields.required("phase")?;
        let field_5 = fields.optional("script")?;
        let field_6 = fields.required("warnings")?;
        let field_7 = fields.optional("widget_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            effective_max_question_length: field_1,
            enabled: field_2,
            ineligible_reason: field_3,
            phase: field_4,
            script: field_5,
            warnings: field_6,
            widget_id: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentWidgetResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        out.put(
            "effective_max_question_length",
            &self.effective_max_question_length,
        )?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "ineligible_reason", &self.ineligible_reason)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "script", &self.script)?;
        out.put("warnings", &self.warnings)?;
        crate::models::codec::put_some(out, "widget_id", &self.widget_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentWidgetResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentWidgetResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
