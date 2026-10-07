// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    ai_agent_budgets_dto::AiAgentBudgetsDto, ai_agent_data_source_dto::AiAgentDataSourceDto,
    ai_agent_desired_state_dto::AiAgentDesiredStateDto,
    ai_agent_inference_dto::AiAgentInferenceDto, ai_agent_mail_dto::AiAgentMailDto,
    ai_agent_status_response::AiAgentStatusResponse,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentResponse {
    pub budgets: AiAgentBudgetsDto,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub context: Option<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub data_sources: Vec<AiAgentDataSourceDto>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub desired_state: AiAgentDesiredStateDto,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub inference: AiAgentInferenceDto,

    pub interfaces: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub mail: Option<AiAgentMailDto>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub mission: Option<String>,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub owner_user_id: String,

    pub question_set: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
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

    #[serde(skip_serializing_if = "Option::is_none")]
    pub speciality: Option<String>,

    pub status: AiAgentStatusResponse,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub subagent_of: Option<String>,

    pub system_prompt: String,

    pub tools: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budgets: AiAgentBudgetsDto,
        created_at: chrono::DateTime<chrono::Utc>,
        data_sources: Vec<AiAgentDataSourceDto>,
        desired_state: AiAgentDesiredStateDto,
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
            budgets,
            context: None,
            created_at,
            data_sources,
            description: None,
            desired_state,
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
