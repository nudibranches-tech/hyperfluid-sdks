// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
};

/// Partial update. Only present fields are applied. Empty strings clear
/// `description` / `context` / `inference.model`.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateAiAgentRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub budgets: Option<Option<AiAgentBudgetsDto>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub context: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub data_sources: Option<Option<Vec<AiAgentDataSourceDto>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub desired_state: Option<Option<AiAgentDesiredStateDto>>,

    /// True detaches the current service account.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub detach_service_account: Option<Option<bool>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub inference: Option<Option<AiAgentInferenceDto>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub interfaces: Option<Option<Vec<String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub mail: Option<Option<AiAgentMailDto>>,

    /// Replaces this capability's own instructions. An empty string clears them.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub mission: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub question_set: Option<Option<Vec<String>>>,

    /// Attach this service account. Ignored when `detach_service_account`.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub service_account_id: Option<Option<uuid::Uuid>>,

    /// Replaces the speciality. An empty string clears it.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub speciality: Option<Option<String>>,

    /// Replaces the owning router. An empty string detaches the subagent.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub subagent_of: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub system_prompt: Option<Option<String>>,

    /// Replaces the tool list. An empty array restores every tool and command.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub tools: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateAiAgentRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            budgets: None,
            context: None,
            data_sources: None,
            description: None,
            desired_state: None,
            detach_service_account: None,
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
