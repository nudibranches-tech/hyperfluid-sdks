// this file is @generated
use serde::{Deserialize, Serialize};

/// Inference selection for an agent.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AiAgentInferenceDto {
    /// Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    /// API key. Required when `provider` is `openrouter`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub api_key_secret_id: Option<uuid::Uuid>,

    /// TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint_url: Option<String>,

    /// Model selection. For `sapience`: `sapience:shared/<name>` or
    /// `sapience:org/<name>`. For `openrouter`: the bare model id
    /// (e.g. `deepseek/deepseek-chat`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// `sapience` (in-cluster LLMaaS, default) or `openrouter` (external).
    pub provider: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentInferenceDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(provider: impl Into<String>) -> Self {
        Self {
            api_key_secret_id: None,
            endpoint_url: None,
            model: None,
            provider: provider.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `api_key_secret_id`.
    #[must_use]
    pub fn api_key_secret_id(mut self, api_key_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.api_key_secret_id = Some(api_key_secret_id.into());
        self
    }

    /// Sets `endpoint_url`.
    #[must_use]
    pub fn endpoint_url(mut self, endpoint_url: impl Into<String>) -> Self {
        self.endpoint_url = Some(endpoint_url.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }
}
