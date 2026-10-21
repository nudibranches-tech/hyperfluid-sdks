// this file is @generated
use serde::{Deserialize, Serialize};

use super::action_parameter::ActionParameter;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateActionTypeRequest {
    pub api_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    pub object_type_id: uuid::Uuid,

    /// One of [`ACTION_OPERATIONS`] (validated by the service).
    pub operation: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameters: Option<Vec<ActionParameter>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateActionTypeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        display_name: impl Into<String>,
        object_type_id: uuid::Uuid,
        operation: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            description: None,
            display_name: display_name.into(),
            object_type_id,
            operation: operation.into(),
            parameters: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(mut self, parameters: impl Into<Vec<ActionParameter>>) -> Self {
        self.parameters = Some(parameters.into());
        self
    }
}
