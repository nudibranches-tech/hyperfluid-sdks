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
}
