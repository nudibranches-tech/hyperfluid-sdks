// this file is @generated

/// Inference selection for an agent.
#[derive(Clone, Debug, PartialEq)]
pub struct AiAgentInferenceDto {
    /// Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    /// API key. Required when `provider` is `openrouter`.
    pub api_key_secret_id: Option<uuid::Uuid>,

    /// TEST-ONLY (#3021): OpenAI-compatible base URL for the `custom` provider.
    pub endpoint_url: Option<String>,

    /// Model selection. For `sapience`: `sapience:shared/<name>` or
    /// `sapience:org/<name>`. For `openrouter`: the bare model id
    /// (e.g. `deepseek/deepseek-chat`).
    pub model: Option<String>,

    /// `sapience` (in-cluster LLMaaS, default) or `openrouter` (external).
    pub provider: String,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for AiAgentInferenceDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("api_key_secret_id")?;
        let field_1 = fields.optional("endpoint_url")?;
        let field_2 = fields.optional("model")?;
        let field_3 = fields.required("provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_key_secret_id: field_0,
            endpoint_url: field_1,
            model: field_2,
            provider: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentInferenceDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "api_key_secret_id", &self.api_key_secret_id)?;
        crate::models::codec::put_some(out, "endpoint_url", &self.endpoint_url)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentInferenceDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentInferenceDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
