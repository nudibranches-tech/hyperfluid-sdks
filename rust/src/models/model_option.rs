// this file is @generated

/// A model the user can run a turn on. `id` is the "providerID/modelID" string
/// the message POST forwards to opencode. The list is opencode's OWN view
/// (`GET /config/providers`) filtered to the workstation's configured inference
/// provider, so every entry is by construction a model opencode can resolve —
/// the entrypoint registers the provider's full catalogue in opencode's config
/// (`dev-workstations/image/entrypoint.sh`, `configure_opencode_provider`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelOption {
    /// The model accepts image input (attachments are handed to it).
    pub attachment: Option<bool>,

    /// Context window length, when the provider reports it.
    pub context: Option<i64>,

    /// "providerID/modelID", e.g. "openrouter/<provider>/<model>".
    pub id: String,

    /// True for the model opencode falls back to when a turn sends no explicit
    /// `model`: opencode's configured `model` (which the entrypoint sets from the
    /// workstation's `inference.model`, else its curated default). Read live from
    /// this workstation's opencode, so it is always this workstation's default.
    /// The picker uses it to name + pre-select the default instead of a generic
    /// "Auto" entry.
    pub is_default: Option<bool>,

    /// Human label, e.g. "Anthropic: Claude 3.5 Sonnet".
    pub label: String,

    /// opencode provider id: "sapience" (in-cluster / local) or "openrouter"
    /// (remote). The picker groups on it.
    pub provider: String,

    /// Provider display name as opencode reports it ("OpenRouter",
    /// "Sapience (in-cluster)"), for the picker's group heading.
    pub provider_name: Option<String>,

    /// The model emits a reasoning trace.
    pub reasoning: Option<bool>,

    /// The model can call tools — an agentic turn needs this.
    pub tool_call: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        label: impl Into<String>,
        provider: impl Into<String>,
    ) -> Self {
        Self {
            attachment: None,
            context: None,
            id: id.into(),
            is_default: None,
            label: label.into(),
            provider: provider.into(),
            provider_name: None,
            reasoning: None,
            tool_call: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("attachment")?;
        let field_1 = fields.optional("context")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("is_default")?;
        let field_4 = fields.required("label")?;
        let field_5 = fields.required("provider")?;
        let field_6 = fields.optional("provider_name")?;
        let field_7 = fields.optional("reasoning")?;
        let field_8 = fields.optional("tool_call")?;
        let rest = fields.rest()?;
        Ok(Self {
            attachment: field_0,
            context: field_1,
            id: field_2,
            is_default: field_3,
            label: field_4,
            provider: field_5,
            provider_name: field_6,
            reasoning: field_7,
            tool_call: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "attachment", &self.attachment)?;
        crate::models::codec::put_some(out, "context", &self.context)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "is_default", &self.is_default)?;
        out.put("label", &self.label)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "provider_name", &self.provider_name)?;
        crate::models::codec::put_some(out, "reasoning", &self.reasoning)?;
        crate::models::codec::put_some(out, "tool_call", &self.tool_call)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
