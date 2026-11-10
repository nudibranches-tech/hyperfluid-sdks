// this file is @generated
use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_decisions_dto::AiAgentDecisionsDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateAiAgentRequest {
    pub budgets: Option<Option<AiAgentBudgetsDto>>,

    /// Extra context appended to the system prompt.
    pub context: Option<Option<String>>,

    /// Data docks the agent may read.
    pub data_sources: Option<Vec<AiAgentDataSourceDto>>,

    pub decisions: Option<Option<AiAgentDecisionsDto>>,

    pub description: Option<Option<String>>,

    pub desired_state: Option<Option<AiAgentDesiredStateDto>>,

    /// Harbor (environment) the agent belongs to. Must be in the path org.
    pub harbor_id: uuid::Uuid,

    pub inference: AiAgentInferenceDto,

    /// Interfaces the agent is reachable from. Defaults to ["web"].
    pub interfaces: Option<Option<Vec<String>>>,

    pub mail: Option<Option<AiAgentMailDto>>,

    /// The user's own instructions for a CAPABILITY, layered on top of the catalogue
    /// preamble in `system_prompt` — which, for a capability, is the console's rather
    /// than the user's. Kept separate so the runtime composes the two in a fixed order
    /// and user text cannot contradict the tool subset the capability was given (#3477).
    pub mission: Option<Option<String>>,

    /// Agent name (unique within the organization; slugified for the CR name).
    ///
    /// Optional for a CAPABILITY: a request naming `subagent_of` and a `speciality`
    /// the platform offers is named `"<agent name> <capability name>"`, so what a
    /// capability is called does not depend on which client created it. Required for
    /// anything else.
    pub name: Option<Option<String>>,

    /// Intent-extraction question set.
    pub question_set: Option<Vec<String>>,

    /// Hyperfluid Service-Account entity id the agent authenticates as. Must
    /// be viewer-scoped. Optional at creation.
    pub service_account_id: Option<Option<uuid::Uuid>>,

    /// What this agent is for, and what a routing agent matches a question
    /// against: `routing`, `platform-ops`, `data-sql`, `documents`, or a value of
    /// your own. Omit for an unspecialized agent.
    pub speciality: Option<Option<String>>,

    /// The routing agent this one answers for, by CR name. Omit for a standalone
    /// agent. A subagent must declare a speciality and cannot have a mailbox.
    pub subagent_of: Option<Option<String>>,

    /// System prompt injected at the start of every agent run.
    ///
    /// Optional when `speciality` names a capability the platform offers: it is then
    /// filled from that capability's catalogue preamble. A preamble is deliberately
    /// not a client's to send — it is measured against the runtime, and a second copy
    /// in a client is a second copy to keep in step. `routing` still requires one:
    /// a router's prompt IS the user's own mission.
    pub system_prompt: Option<Option<String>>,

    /// Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
    /// `hfctl:<command>`. An empty array means every tool and command.
    ///
    /// Omitting the field — which is not the same as sending `[]` — takes the subset
    /// the `speciality` comes with: the capability's own from the catalogue, or
    /// `ask_sender` + `ask_subagent` for `routing`.
    pub tools: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAiAgentRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_id: uuid::Uuid, inference: AiAgentInferenceDto) -> Self {
        Self {
            budgets: None,
            context: None,
            data_sources: None,
            decisions: None,
            description: None,
            desired_state: None,
            harbor_id,
            inference,
            interfaces: None,
            mail: None,
            mission: None,
            name: None,
            question_set: None,
            service_account_id: None,
            speciality: None,
            subagent_of: None,
            system_prompt: None,
            tools: None,
            extra: serde_json::Map::new(),
        }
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
        self.data_sources = Some(data_sources.into());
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

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }

    /// Sets `question_set`.
    #[must_use]
    pub fn question_set(mut self, question_set: impl Into<Vec<String>>) -> Self {
        self.question_set = Some(question_set.into());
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

impl crate::models::codec::Decode for CreateAiAgentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("budgets")?;
        let field_1 = fields.nullable("context")?;
        let field_2 = fields.optional("data_sources")?;
        let field_3 = fields.nullable("decisions")?;
        let field_4 = fields.nullable("description")?;
        let field_5 = fields.nullable("desired_state")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.required("inference")?;
        let field_8 = fields.nullable("interfaces")?;
        let field_9 = fields.nullable("mail")?;
        let field_10 = fields.nullable("mission")?;
        let field_11 = fields.nullable("name")?;
        let field_12 = fields.optional("question_set")?;
        let field_13 = fields.nullable("service_account_id")?;
        let field_14 = fields.nullable("speciality")?;
        let field_15 = fields.nullable("subagent_of")?;
        let field_16 = fields.nullable("system_prompt")?;
        let field_17 = fields.nullable("tools")?;
        let rest = fields.rest()?;
        Ok(Self {
            budgets: field_0,
            context: field_1,
            data_sources: field_2,
            decisions: field_3,
            description: field_4,
            desired_state: field_5,
            harbor_id: field_6,
            inference: field_7,
            interfaces: field_8,
            mail: field_9,
            mission: field_10,
            name: field_11,
            question_set: field_12,
            service_account_id: field_13,
            speciality: field_14,
            subagent_of: field_15,
            system_prompt: field_16,
            tools: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateAiAgentRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budgets", &self.budgets)?;
        crate::models::codec::put_some(out, "context", &self.context)?;
        crate::models::codec::put_some(out, "data_sources", &self.data_sources)?;
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "desired_state", &self.desired_state)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("inference", &self.inference)?;
        crate::models::codec::put_some(out, "interfaces", &self.interfaces)?;
        crate::models::codec::put_some(out, "mail", &self.mail)?;
        crate::models::codec::put_some(out, "mission", &self.mission)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "question_set", &self.question_set)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        crate::models::codec::put_some(out, "speciality", &self.speciality)?;
        crate::models::codec::put_some(out, "subagent_of", &self.subagent_of)?;
        crate::models::codec::put_some(out, "system_prompt", &self.system_prompt)?;
        crate::models::codec::put_some(out, "tools", &self.tools)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateAiAgentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateAiAgentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
