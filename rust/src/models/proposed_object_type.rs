// this file is @generated
use serde::{Deserialize, Serialize};

use super::proposed_property::ProposedProperty;

/// One proposed [`ObjectType`], ungrounded (no `id`/`organization_id` — those
/// only exist once `apply_proposal` persists it).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ProposedObjectType {
    pub api_name: String,

    pub backing_table: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub display_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub plural_display_name: Option<String>,

    pub primary_key_column: String,

    pub properties: Vec<ProposedProperty>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposedObjectType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        backing_table: impl Into<String>,
        display_name: impl Into<String>,
        primary_key_column: impl Into<String>,
        properties: Vec<ProposedProperty>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            backing_table: backing_table.into(),
            description: None,
            display_name: display_name.into(),
            plural_display_name: None,
            primary_key_column: primary_key_column.into(),
            properties,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `plural_display_name`.
    #[must_use]
    pub fn plural_display_name(mut self, plural_display_name: impl Into<String>) -> Self {
        self.plural_display_name = Some(plural_display_name.into());
        self
    }
}
