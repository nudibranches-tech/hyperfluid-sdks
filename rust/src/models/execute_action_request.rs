// this file is @generated
use serde::{Deserialize, Serialize};

/// Body for `POST /ontology/action-types/{id}/execute` — the caller-supplied
/// values, keyed by parameter `api_name`. `primary_key` identifies the target
/// row and is required for `modify`/`delete` (ignored for `create`).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct ExecuteActionRequest {
    /// `parameter api_name -> value`. Each key must name a declared parameter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameters: Option<std::collections::HashMap<String, serde_json::Value>>,

    /// Primary-key value of the row to modify/delete (rendered via the PK
    /// property's typed literal). Required for `modify`/`delete`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary_key: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteActionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            parameters: None,
            primary_key: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(
        mut self,
        parameters: impl Into<std::collections::HashMap<String, serde_json::Value>>,
    ) -> Self {
        self.parameters = Some(parameters.into());
        self
    }

    /// Sets `primary_key`.
    #[must_use]
    pub fn primary_key(mut self, primary_key: impl Into<String>) -> Self {
        self.primary_key = Some(primary_key.into());
        self
    }
}
