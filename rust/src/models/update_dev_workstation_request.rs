// this file is @generated
use serde::{Deserialize, Serialize};

/// Partial update of a workstation's inference settings. Every field is
/// optional; only present fields are applied to the CR `spec.inference`.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDevWorkstationRequest {
    /// Provider-qualified opencode model id to default to. When present (even
    /// empty), replaces the workstation's default model; an empty string clears
    /// it so the entrypoint's curated default applies again.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub inference_model: Option<Option<String>>,

    /// Inference provider: `sapience` (in-cluster LLMaaS), `openrouter`
    /// (external), or `claude` (Claude Code as the workstation agent). When
    /// present, replaces the workstation's provider.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub inference_provider: Option<Option<String>>,

    /// Id of a Passe Partout secret of type `plaintext` holding the OpenRouter
    /// API key. When present, replaces the workstation's key secret reference.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub openrouter_key_secret_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDevWorkstationRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            inference_model: None,
            inference_provider: None,
            openrouter_key_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
