// this file is @generated
use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_decisions_dto::AiAgentDecisionsDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
    workload_egress::WorkloadEgress,
};

/// Partial update. Only present fields are applied. Empty strings clear
/// `description` / `context` / `inference.model`.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateAiAgentRequest {
    /// Let the chat channels (Matrix, Slack, Discord) drive this agent although its
    /// tools include general `hfctl` (or every tool), i.e. the organization's
    /// service account. `false` removes the override; a channel that
    /// needs it is then refused.
    pub allow_platform_tools: Option<Option<bool>>,

    pub budgets: Option<Option<AiAgentBudgetsDto>>,

    pub context: Option<Option<String>>,

    pub data_sources: Option<Option<Vec<AiAgentDataSourceDto>>>,

    pub decisions: Option<Option<AiAgentDecisionsDto>>,

    pub description: Option<Option<String>>,

    pub desired_state: Option<Option<AiAgentDesiredStateDto>>,

    /// True detaches the current service account.
    pub detach_service_account: Option<Option<bool>>,

    pub egress: Option<Option<WorkloadEgress>>,

    pub inference: Option<Option<AiAgentInferenceDto>>,

    pub interfaces: Option<Option<Vec<String>>>,

    pub mail: Option<Option<AiAgentMailDto>>,

    /// Replaces this capability's own instructions. An empty string clears them.
    pub mission: Option<Option<String>>,

    pub question_set: Option<Option<Vec<String>>>,

    /// Attach this service account. Ignored when `detach_service_account`.
    pub service_account_id: Option<Option<uuid::Uuid>>,

    /// Replaces the speciality. An empty string clears it.
    pub speciality: Option<Option<String>>,

    /// Replaces the owning router. An empty string detaches the subagent.
    pub subagent_of: Option<Option<String>>,

    pub system_prompt: Option<Option<String>>,

    /// Replaces the tool list. An empty array restores every tool and command.
    pub tools: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateAiAgentRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allow_platform_tools: None,
            budgets: None,
            context: None,
            data_sources: None,
            decisions: None,
            description: None,
            desired_state: None,
            detach_service_account: None,
            egress: None,
            inference: None,
            interfaces: None,
            mail: None,
            mission: None,
            question_set: None,
            service_account_id: None,
            speciality: None,
            subagent_of: None,
            system_prompt: None,
            tools: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_platform_tools`.
    #[must_use]
    pub fn allow_platform_tools(mut self, allow_platform_tools: impl Into<bool>) -> Self {
        self.allow_platform_tools = Some(Some(allow_platform_tools.into()));
        self
    }

    /// Sends `allow_platform_tools` as `null`, clearing it.
    #[must_use]
    pub fn clear_allow_platform_tools(mut self) -> Self {
        self.allow_platform_tools = Some(None);
        self
    }

    /// Sets `budgets`.
    #[must_use]
    pub fn budgets(mut self, budgets: impl Into<AiAgentBudgetsDto>) -> Self {
        self.budgets = Some(Some(budgets.into()));
        self
    }

    /// Sends `budgets` as `null`, clearing it.
    #[must_use]
    pub fn clear_budgets(mut self) -> Self {
        self.budgets = Some(None);
        self
    }

    /// Sets `context`.
    #[must_use]
    pub fn context(mut self, context: impl Into<String>) -> Self {
        self.context = Some(Some(context.into()));
        self
    }

    /// Sends `context` as `null`, clearing it.
    #[must_use]
    pub fn clear_context(mut self) -> Self {
        self.context = Some(None);
        self
    }

    /// Sets `data_sources`.
    #[must_use]
    pub fn data_sources(mut self, data_sources: impl Into<Vec<AiAgentDataSourceDto>>) -> Self {
        self.data_sources = Some(Some(data_sources.into()));
        self
    }

    /// Sends `data_sources` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_sources(mut self) -> Self {
        self.data_sources = Some(None);
        self
    }

    /// Sets `decisions`.
    #[must_use]
    pub fn decisions(mut self, decisions: impl Into<AiAgentDecisionsDto>) -> Self {
        self.decisions = Some(Some(decisions.into()));
        self
    }

    /// Sends `decisions` as `null`, clearing it.
    #[must_use]
    pub fn clear_decisions(mut self) -> Self {
        self.decisions = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `desired_state`.
    #[must_use]
    pub fn desired_state(mut self, desired_state: impl Into<AiAgentDesiredStateDto>) -> Self {
        self.desired_state = Some(Some(desired_state.into()));
        self
    }

    /// Sends `desired_state` as `null`, clearing it.
    #[must_use]
    pub fn clear_desired_state(mut self) -> Self {
        self.desired_state = Some(None);
        self
    }

    /// Sets `detach_service_account`.
    #[must_use]
    pub fn detach_service_account(mut self, detach_service_account: impl Into<bool>) -> Self {
        self.detach_service_account = Some(Some(detach_service_account.into()));
        self
    }

    /// Sends `detach_service_account` as `null`, clearing it.
    #[must_use]
    pub fn clear_detach_service_account(mut self) -> Self {
        self.detach_service_account = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `inference`.
    #[must_use]
    pub fn inference(mut self, inference: impl Into<AiAgentInferenceDto>) -> Self {
        self.inference = Some(Some(inference.into()));
        self
    }

    /// Sends `inference` as `null`, clearing it.
    #[must_use]
    pub fn clear_inference(mut self) -> Self {
        self.inference = Some(None);
        self
    }

    /// Sets `interfaces`.
    #[must_use]
    pub fn interfaces(mut self, interfaces: impl Into<Vec<String>>) -> Self {
        self.interfaces = Some(Some(interfaces.into()));
        self
    }

    /// Sends `interfaces` as `null`, clearing it.
    #[must_use]
    pub fn clear_interfaces(mut self) -> Self {
        self.interfaces = Some(None);
        self
    }

    /// Sets `mail`.
    #[must_use]
    pub fn mail(mut self, mail: impl Into<AiAgentMailDto>) -> Self {
        self.mail = Some(Some(mail.into()));
        self
    }

    /// Sends `mail` as `null`, clearing it.
    #[must_use]
    pub fn clear_mail(mut self) -> Self {
        self.mail = Some(None);
        self
    }

    /// Sets `mission`.
    #[must_use]
    pub fn mission(mut self, mission: impl Into<String>) -> Self {
        self.mission = Some(Some(mission.into()));
        self
    }

    /// Sends `mission` as `null`, clearing it.
    #[must_use]
    pub fn clear_mission(mut self) -> Self {
        self.mission = Some(None);
        self
    }

    /// Sets `question_set`.
    #[must_use]
    pub fn question_set(mut self, question_set: impl Into<Vec<String>>) -> Self {
        self.question_set = Some(Some(question_set.into()));
        self
    }

    /// Sends `question_set` as `null`, clearing it.
    #[must_use]
    pub fn clear_question_set(mut self) -> Self {
        self.question_set = Some(None);
        self
    }

    /// Sets `service_account_id`.
    #[must_use]
    pub fn service_account_id(mut self, service_account_id: impl Into<uuid::Uuid>) -> Self {
        self.service_account_id = Some(Some(service_account_id.into()));
        self
    }

    /// Sends `service_account_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_service_account_id(mut self) -> Self {
        self.service_account_id = Some(None);
        self
    }

    /// Sets `speciality`.
    #[must_use]
    pub fn speciality(mut self, speciality: impl Into<String>) -> Self {
        self.speciality = Some(Some(speciality.into()));
        self
    }

    /// Sends `speciality` as `null`, clearing it.
    #[must_use]
    pub fn clear_speciality(mut self) -> Self {
        self.speciality = Some(None);
        self
    }

    /// Sets `subagent_of`.
    #[must_use]
    pub fn subagent_of(mut self, subagent_of: impl Into<String>) -> Self {
        self.subagent_of = Some(Some(subagent_of.into()));
        self
    }

    /// Sends `subagent_of` as `null`, clearing it.
    #[must_use]
    pub fn clear_subagent_of(mut self) -> Self {
        self.subagent_of = Some(None);
        self
    }

    /// Sets `system_prompt`.
    #[must_use]
    pub fn system_prompt(mut self, system_prompt: impl Into<String>) -> Self {
        self.system_prompt = Some(Some(system_prompt.into()));
        self
    }

    /// Sends `system_prompt` as `null`, clearing it.
    #[must_use]
    pub fn clear_system_prompt(mut self) -> Self {
        self.system_prompt = Some(None);
        self
    }

    /// Sets `tools`.
    #[must_use]
    pub fn tools(mut self, tools: impl Into<Vec<String>>) -> Self {
        self.tools = Some(Some(tools.into()));
        self
    }

    /// Sends `tools` as `null`, clearing it.
    #[must_use]
    pub fn clear_tools(mut self) -> Self {
        self.tools = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateAiAgentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("allow_platform_tools")?;
        let field_1 = fields.nullable("budgets")?;
        let field_2 = fields.nullable("context")?;
        let field_3 = fields.nullable("data_sources")?;
        let field_4 = fields.nullable("decisions")?;
        let field_5 = fields.nullable("description")?;
        let field_6 = fields.nullable("desired_state")?;
        let field_7 = fields.nullable("detach_service_account")?;
        let field_8 = fields.nullable("egress")?;
        let field_9 = fields.nullable("inference")?;
        let field_10 = fields.nullable("interfaces")?;
        let field_11 = fields.nullable("mail")?;
        let field_12 = fields.nullable("mission")?;
        let field_13 = fields.nullable("question_set")?;
        let field_14 = fields.nullable("service_account_id")?;
        let field_15 = fields.nullable("speciality")?;
        let field_16 = fields.nullable("subagent_of")?;
        let field_17 = fields.nullable("system_prompt")?;
        let field_18 = fields.nullable("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_platform_tools: field_0,
            budgets: field_1,
            context: field_2,
            data_sources: field_3,
            decisions: field_4,
            description: field_5,
            desired_state: field_6,
            detach_service_account: field_7,
            egress: field_8,
            inference: field_9,
            interfaces: field_10,
            mail: field_11,
            mission: field_12,
            question_set: field_13,
            service_account_id: field_14,
            speciality: field_15,
            subagent_of: field_16,
            system_prompt: field_17,
            tools: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateAiAgentRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_platform_tools", &self.allow_platform_tools)?;
        crate::models::codec::put_some(out, "budgets", &self.budgets)?;
        crate::models::codec::put_some(out, "context", &self.context)?;
        crate::models::codec::put_some(out, "data_sources", &self.data_sources)?;
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "desired_state", &self.desired_state)?;
        crate::models::codec::put_some(
            out,
            "detach_service_account",
            &self.detach_service_account,
        )?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "inference", &self.inference)?;
        crate::models::codec::put_some(out, "interfaces", &self.interfaces)?;
        crate::models::codec::put_some(out, "mail", &self.mail)?;
        crate::models::codec::put_some(out, "mission", &self.mission)?;
        crate::models::codec::put_some(out, "question_set", &self.question_set)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "speciality", &self.speciality)?;
        crate::models::codec::put_some(out, "subagent_of", &self.subagent_of)?;
        crate::models::codec::put_some(out, "system_prompt", &self.system_prompt)?;
        crate::models::codec::put_some(out, "tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateAiAgentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateAiAgentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
