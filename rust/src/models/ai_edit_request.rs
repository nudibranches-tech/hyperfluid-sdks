// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AiEditRequest {
    /// Optional surrounding code (rest of the file / function) for context. Sent
    /// for reference only — the model must not echo it back.
    pub context: Option<Option<String>>,

    /// Natural-language instruction, e.g. "add error handling", "make it async".
    pub instruction: String,

    /// Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
    pub language: Option<Option<String>>,

    /// Override the model id for this edit (paired with `provider`). Falls back to
    /// the workstation's configured model when unset.
    pub model: Option<Option<String>>,

    /// Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
    /// so the IDE can pick the inline-edit model independently of the agent (the
    /// per-VM inline selector). Falls back to the workstation's configured
    /// provider when unset. The key is still resolved server-side from the
    /// workstation's own secrets, so the override can't exfiltrate anything.
    pub provider: Option<Option<String>>,

    /// The code the user selected to rewrite.
    pub selection: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiEditRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(instruction: impl Into<String>, selection: impl Into<String>) -> Self {
        Self {
            context: None,
            instruction: instruction.into(),
            language: None,
            model: None,
            provider: None,
            selection: selection.into(),
            extra: serde_json::Map::new(),
        }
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

    /// Sets `language`.
    #[must_use]
    pub fn language(mut self, language: impl Into<String>) -> Self {
        self.language = Some(Some(language.into()));
        self
    }

    /// Sends `language` as `null`, clearing it.
    #[must_use]
    pub fn clear_language(mut self) -> Self {
        self.language = Some(None);
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }

    /// Sets `provider`.
    #[must_use]
    pub fn provider(mut self, provider: impl Into<String>) -> Self {
        self.provider = Some(Some(provider.into()));
        self
    }

    /// Sends `provider` as `null`, clearing it.
    #[must_use]
    pub fn clear_provider(mut self) -> Self {
        self.provider = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AiEditRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("context")?;
        let field_1 = fields.required("instruction")?;
        let field_2 = fields.nullable("language")?;
        let field_3 = fields.nullable("model")?;
        let field_4 = fields.nullable("provider")?;
        let field_5 = fields.required("selection")?;
        let rest = fields.rest()?;
        Ok(Self {
            context: field_0,
            instruction: field_1,
            language: field_2,
            model: field_3,
            provider: field_4,
            selection: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiEditRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "context", &self.context)?;
        out.put("instruction", &self.instruction)?;
        crate::models::codec::put_some(out, "language", &self.language)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "provider", &self.provider)?;
        out.put("selection", &self.selection)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiEditRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiEditRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
