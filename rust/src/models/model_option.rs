// this file is @generated
use serde::{Deserialize, Serialize};

/// A model the user can run a turn on. `id` is the "providerID/modelID" string
/// the message POST forwards to opencode. The list is opencode's OWN view
/// (`GET /config/providers`) filtered to the workstation's configured inference
/// provider, so every entry is by construction a model opencode can resolve —
/// the entrypoint registers the provider's full catalogue in opencode's config
/// (`dev-workstations/image/entrypoint.sh`, `configure_opencode_provider`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ModelOption {
    /// The model accepts image input (attachments are handed to it).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub attachment: Option<bool>,

    /// Context window length, when the provider reports it.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub context: Option<i64>,

    /// "providerID/modelID", e.g. "openrouter/anthropic/claude-3.5-sonnet".
    pub id: String,

    /// True for the model opencode falls back to when a turn sends no explicit
    /// `model`: opencode's configured `model` (which the entrypoint sets from the
    /// workstation's `inference.model`, else its curated default). Read live from
    /// this workstation's opencode, so it is always this workstation's default.
    /// The picker uses it to name + pre-select the default instead of a generic
    /// "Auto" entry.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub is_default: Option<bool>,

    /// Human label, e.g. "Anthropic: Claude 3.5 Sonnet".
    pub label: String,

    /// opencode provider id: "sapience" (in-cluster / local) or "openrouter"
    /// (remote). The picker groups on it.
    pub provider: String,

    /// Provider display name as opencode reports it ("OpenRouter",
    /// "Sapience (in-cluster)"), for the picker's group heading.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub provider_name: Option<String>,

    /// The model emits a reasoning trace.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub reasoning: Option<bool>,

    /// The model can call tools — an agentic turn needs this.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tool_call: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
