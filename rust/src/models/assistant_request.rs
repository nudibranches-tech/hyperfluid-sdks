// this file is @generated
use serde::{Deserialize, Serialize};

/// A natural-language question about the org's ontology. The assistant is
/// grounded ONLY on the semantic definitions (object types, properties, links,
/// actions) — pure console-DB metadata, no Trino — so it can answer "how do
/// Patient and Encounter relate?" or "what can I do to an Encounter?" and point
/// the user at the right object type / action to open next. It resolves no
/// instances itself; navigating to real rows stays the (JWT-governed) instance
/// layer's job.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AssistantRequest {
    /// Model override, same contract as [`GenerateOntologyRequest::model`];
    /// `None` uses the deployment's configured copilot model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AssistantRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>) -> Self {
        Self {
            model: None,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }
}
