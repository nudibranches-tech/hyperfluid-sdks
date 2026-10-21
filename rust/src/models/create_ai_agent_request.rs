// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateAiAgentRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub budgets: Option<AiAgentBudgetsDto>,

    /// Extra context appended to the system prompt.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub context: Option<String>,

    /// Data docks the agent may read.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_sources: Option<Vec<AiAgentDataSourceDto>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub desired_state: Option<AiAgentDesiredStateDto>,

    /// Harbor (environment) the agent belongs to. Must be in the path org.
    pub harbor_id: uuid::Uuid,

    pub inference: AiAgentInferenceDto,

    /// Interfaces the agent is reachable from. Defaults to ["web"].
    #[serde(skip_serializing_if = "Option::is_none")]
    pub interfaces: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub mail: Option<AiAgentMailDto>,

    /// The user's own instructions for a CAPABILITY, layered on top of the catalogue
    /// preamble in `system_prompt` — which, for a capability, is the console's rather
    /// than the user's. Kept separate so the runtime composes the two in a fixed order
    /// and user text cannot contradict the tool subset the capability was given (#3477).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mission: Option<String>,

    /// Agent name (unique within the organization; slugified for the CR name).
    ///
    /// Optional for a CAPABILITY: a request naming `subagent_of` and a `speciality`
    /// the platform offers is named `"<agent name> <capability name>"`, so what a
    /// capability is called does not depend on which client created it. Required for
    /// anything else.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Intent-extraction question set.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub question_set: Option<Vec<String>>,

    /// Hyperfluid Service-Account entity id the agent authenticates as. Must
    /// be viewer-scoped. Optional at creation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub service_account_id: Option<uuid::Uuid>,

    /// What this agent is for, and what a routing agent matches a question
    /// against: `routing`, `platform-ops`, `data-sql`, `documents`, or a value of
    /// your own. Omit for an unspecialized agent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub speciality: Option<String>,

    /// The routing agent this one answers for, by CR name. Omit for a standalone
    /// agent. A subagent must declare a speciality and cannot have a mailbox.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subagent_of: Option<String>,

    /// System prompt injected at the start of every agent run.
    ///
    /// Optional when `speciality` names a capability the platform offers: it is then
    /// filled from that capability's catalogue preamble. A preamble is deliberately
    /// not a client's to send — it is measured against the runtime, and a second copy
    /// in a client is a second copy to keep in step. `routing` still requires one:
    /// a router's prompt IS the user's own mission.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub system_prompt: Option<String>,

    /// Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
    /// `hfctl:<command>`. An empty array means every tool and command.
    ///
    /// Omitting the field — which is not the same as sending `[]` — takes the subset
    /// the `speciality` comes with: the capability's own from the catalogue, or
    /// `ask_sender` + `ask_subagent` for `routing`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tools: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.budgets = Some(budgets.into());
        self
    }

    /// Sets `context`.
    #[must_use]
    pub fn context(mut self, context: impl Into<String>) -> Self {
        self.context = Some(context.into());
        self
    }

    /// Sets `data_sources`.
    #[must_use]
    pub fn data_sources(mut self, data_sources: impl Into<Vec<AiAgentDataSourceDto>>) -> Self {
        self.data_sources = Some(data_sources.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `desired_state`.
    #[must_use]
    pub fn desired_state(mut self, desired_state: impl Into<AiAgentDesiredStateDto>) -> Self {
        self.desired_state = Some(desired_state.into());
        self
    }

    /// Sets `interfaces`.
    #[must_use]
    pub fn interfaces(mut self, interfaces: impl Into<Vec<String>>) -> Self {
        self.interfaces = Some(interfaces.into());
        self
    }

    /// Sets `mail`.
    #[must_use]
    pub fn mail(mut self, mail: impl Into<AiAgentMailDto>) -> Self {
        self.mail = Some(mail.into());
        self
    }

    /// Sets `mission`.
    #[must_use]
    pub fn mission(mut self, mission: impl Into<String>) -> Self {
        self.mission = Some(mission.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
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
        self.service_account_id = Some(service_account_id.into());
        self
    }

    /// Sets `speciality`.
    #[must_use]
    pub fn speciality(mut self, speciality: impl Into<String>) -> Self {
        self.speciality = Some(speciality.into());
        self
    }

    /// Sets `subagent_of`.
    #[must_use]
    pub fn subagent_of(mut self, subagent_of: impl Into<String>) -> Self {
        self.subagent_of = Some(subagent_of.into());
        self
    }

    /// Sets `system_prompt`.
    #[must_use]
    pub fn system_prompt(mut self, system_prompt: impl Into<String>) -> Self {
        self.system_prompt = Some(system_prompt.into());
        self
    }

    /// Sets `tools`.
    #[must_use]
    pub fn tools(mut self, tools: impl Into<Vec<String>>) -> Self {
        self.tools = Some(tools.into());
        self
    }
}
