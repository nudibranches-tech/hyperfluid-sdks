// this file is @generated
use serde::{Deserialize, Serialize};

/// Placeholder definition for dynamic labels.
/// Used to extract variable parts from documents (dates, names, etc.)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DynamicLabelPlaceholder {
    /// Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")
    pub format: String,

    /// Unique identifier for this placeholder (e.g., "year", "employee_name")
    pub id: String,

    /// Validation rules for the extracted value
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rules: Option<Vec<String>>,

    /// Instructions for the LLM on how to extract this value from the document
    pub source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DynamicLabelPlaceholder {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        format: impl Into<String>,
        id: impl Into<String>,
        source: impl Into<String>,
    ) -> Self {
        Self {
            format: format.into(),
            id: id.into(),
            rules: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `rules`.
    #[must_use]
    pub fn rules(mut self, rules: impl Into<Vec<String>>) -> Self {
        self.rules = Some(rules.into());
        self
    }
}
