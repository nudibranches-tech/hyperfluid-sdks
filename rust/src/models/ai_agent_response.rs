// this file is @generated
use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_decisions_dto::AiAgentDecisionsDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
    ai_agent_status_response::AiAgentStatusResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentResponse {
    /// The chat channels may drive general `hfctl` (ADR-0058 §3).
    pub allow_platform_tools: Option<bool>,

    pub budgets: AiAgentBudgetsDto,

    pub context: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_sources: Vec<AiAgentDataSourceDto>,

    pub decisions: Option<AiAgentDecisionsDto>,

    pub description: Option<String>,

    pub desired_state: AiAgentDesiredStateDto,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub inference: AiAgentInferenceDto,

    pub interfaces: Vec<String>,

    pub mail: Option<AiAgentMailDto>,

    pub mission: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub owner_user_id: String,

    pub question_set: Vec<String>,

    pub service_account_id: Option<uuid::Uuid>,

    /// This agent's URL-safe identifier: its display name, slugified.
    ///
    /// Exposed because `subagent_of` is resolved against this value, so a caller
    /// attaching a capability to this agent needs the identifier the platform will look
    /// for. The alternative — re-implementing `slugify` in the caller — puts that rule in
    /// two languages, and a disagreement between them leaves a capability waiting forever
    /// for a parent that does not exist.
    ///
    /// Named `slug` rather than after the object it happens to name: an external API
    /// should not teach a caller the platform's internals, and the value is a slug
    /// whatever stores it (review on #3485).
    pub slug: String,

    pub speciality: Option<String>,

    pub status: AiAgentStatusResponse,

    pub subagent_of: Option<String>,

    pub system_prompt: String,

    pub tools: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budgets: AiAgentBudgetsDto,
        created_at: chrono::DateTime<chrono::Utc>,
        data_sources: Vec<AiAgentDataSourceDto>,
        desired_state: impl Into<AiAgentDesiredStateDto>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        inference: AiAgentInferenceDto,
        interfaces: Vec<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        owner_user_id: impl Into<String>,
        question_set: Vec<String>,
        slug: impl Into<String>,
        status: AiAgentStatusResponse,
        system_prompt: impl Into<String>,
        tools: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            allow_platform_tools: None,
            budgets,
            context: None,
            created_at,
            data_sources,
            decisions: None,
            description: None,
            desired_state: desired_state.into(),
            harbor_id,
            id,
            inference,
            interfaces,
            mail: None,
            mission: None,
            name: name.into(),
            organization_id,
            owner_user_id: owner_user_id.into(),
            question_set,
            service_account_id: None,
            slug: slug.into(),
            speciality: None,
            status,
            subagent_of: None,
            system_prompt: system_prompt.into(),
            tools,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allow_platform_tools")?;
        let field_1 = fields.required("budgets")?;
        let field_2 = fields.optional("context")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("data_sources")?;
        let field_5 = fields.optional("decisions")?;
        let field_6 = fields.optional("description")?;
        let field_7 = fields.required("desired_state")?;
        let field_8 = fields.required("harbor_id")?;
        let field_9 = fields.required("id")?;
        let field_10 = fields.required("inference")?;
        let field_11 = fields.required("interfaces")?;
        let field_12 = fields.optional("mail")?;
        let field_13 = fields.optional("mission")?;
        let field_14 = fields.required("name")?;
        let field_15 = fields.required("organization_id")?;
        let field_16 = fields.required("owner_user_id")?;
        let field_17 = fields.required("question_set")?;
        let field_18 = fields.optional("service_account_id")?;
        let field_19 = fields.required("slug")?;
        let field_20 = fields.optional("speciality")?;
        let field_21 = fields.required("status")?;
        let field_22 = fields.optional("subagent_of")?;
        let field_23 = fields.required("system_prompt")?;
        let field_24 = fields.required("tools")?;
        let field_25 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_platform_tools: field_0,
            budgets: field_1,
            context: field_2,
            created_at: field_3,
            data_sources: field_4,
            decisions: field_5,
            description: field_6,
            desired_state: field_7,
            harbor_id: field_8,
            id: field_9,
            inference: field_10,
            interfaces: field_11,
            mail: field_12,
            mission: field_13,
            name: field_14,
            organization_id: field_15,
            owner_user_id: field_16,
            question_set: field_17,
            service_account_id: field_18,
            slug: field_19,
            speciality: field_20,
            status: field_21,
            subagent_of: field_22,
            system_prompt: field_23,
            tools: field_24,
            updated_at: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_platform_tools", &self.allow_platform_tools)?;
        out.put("budgets", &self.budgets)?;
        crate::models::codec::put_some(out, "context", &self.context)?;
        out.put("created_at", &self.created_at)?;
        out.put("data_sources", &self.data_sources)?;
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("desired_state", &self.desired_state)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("inference", &self.inference)?;
        out.put("interfaces", &self.interfaces)?;
        crate::models::codec::put_some(out, "mail", &self.mail)?;
        crate::models::codec::put_some(out, "mission", &self.mission)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("owner_user_id", &self.owner_user_id)?;
        out.put("question_set", &self.question_set)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "speciality", &self.speciality)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "subagent_of", &self.subagent_of)?;
        out.put("system_prompt", &self.system_prompt)?;
        out.put("tools", &self.tools)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
