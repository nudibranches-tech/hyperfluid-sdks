// this file is @generated
use super::inference_provider::InferenceProvider;

/// The provider, the model and the key a catalog calls. The key is never here: `secret_id` is the
/// id of a console secret, read server-side at call time and never returned by any route.
#[derive(Clone, Debug, PartialEq)]
pub struct AiModel {
    /// `sapience:flavor|shared|org/<name>` for Sapience, the provider's own id otherwise
    /// (`anthropic/claude-sonnet-4.5` on OpenRouter, `claude-sonnet-4-5` on Anthropic).
    pub model: String,

    pub provider: InferenceProvider,

    /// The org-scoped `plaintext` secret holding the key: required for `openrouter` and `claude`,
    /// absent for `sapience`, which needs no key.
    pub secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiModel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(model: impl Into<String>, provider: impl Into<InferenceProvider>) -> Self {
        Self {
            model: model.into(),
            provider: provider.into(),
            secret_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `secret_id`.
    #[must_use]
    pub fn secret_id(mut self, secret_id: impl Into<uuid::Uuid>) -> Self {
        self.secret_id = Some(secret_id.into());
        self
    }
}

impl crate::models::codec::Decode for AiModel {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("model")?;
        let field_1 = fields.required("provider")?;
        let field_2 = fields.optional("secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            provider: field_1,
            secret_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiModel {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("model", &self.model)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "secret_id", &self.secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiModel {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiModel {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
