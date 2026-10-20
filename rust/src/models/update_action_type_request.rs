// this file is @generated
use serde::{Deserialize, Serialize};

use super::action_parameter::ActionParameter;

/// `api_name` and `object_type_id` are deliberately absent — like
/// [`ObjectType::api_name`] and a link's endpoints, they are the action's
/// structural identity; retargeting is modelled as delete+recreate.
///
/// PATCH semantics are COALESCE-based: an absent/`null` field is left
/// unchanged, and the nullable `description` cannot be cleared back to
/// `NULL` via PATCH (`parameters` is not nullable — send `[]` to empty it).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateActionTypeRequest {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub description: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub display_name: Option<Option<String>>,

    /// One of [`ACTION_OPERATIONS`] when present (validated by the service).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub operation: Option<Option<String>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub parameters: Option<Option<Vec<ActionParameter>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateActionTypeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            display_name: None,
            operation: None,
            parameters: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `operation`.
    #[must_use]
    pub fn operation(mut self, operation: impl Into<String>) -> Self {
        self.operation = Some(Some(operation.into()));
        self
    }

    /// Sends `operation` as `null`, clearing it.
    #[must_use]
    pub fn clear_operation(mut self) -> Self {
        self.operation = Some(None);
        self
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(mut self, parameters: impl Into<Vec<ActionParameter>>) -> Self {
        self.parameters = Some(Some(parameters.into()));
        self
    }

    /// Sends `parameters` as `null`, clearing it.
    #[must_use]
    pub fn clear_parameters(mut self) -> Self {
        self.parameters = Some(None);
        self
    }
}
