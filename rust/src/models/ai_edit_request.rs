// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AiEditRequest {
    /// Optional surrounding code (rest of the file / function) for context. Sent
    /// for reference only — the model must not echo it back.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub context: Option<String>,

    /// Natural-language instruction, e.g. "add error handling", "make it async".
    pub instruction: String,

    /// Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub language: Option<String>,

    /// Override the model id for this edit (paired with `provider`). Falls back to
    /// the workstation's configured model when unset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
    /// so the IDE can pick the inline-edit model independently of the agent (the
    /// per-VM inline selector). Falls back to the workstation's configured
    /// provider when unset. The key is still resolved server-side from the
    /// workstation's own secrets, so the override can't exfiltrate anything.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub provider: Option<String>,

    /// The code the user selected to rewrite.
    pub selection: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
        self.context = Some(context.into());
        self
    }

    /// Sets `language`.
    #[must_use]
    pub fn language(mut self, language: impl Into<String>) -> Self {
        self.language = Some(language.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `provider`.
    #[must_use]
    pub fn provider(mut self, provider: impl Into<String>) -> Self {
        self.provider = Some(provider.into());
        self
    }
}
