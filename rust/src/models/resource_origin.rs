// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ResourceOrigin {
    pub deletion_protected: bool,

    /// Extensible controller type: app_template, system, airflow, dagster, etc.
    pub source_type: String,

    /// Installation name or system component identifier, not a display name.
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceOrigin {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        deletion_protected: bool,
        source_type: impl Into<String>,
        value: impl Into<String>,
    ) -> Self {
        Self {
            deletion_protected,
            source_type: source_type.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
