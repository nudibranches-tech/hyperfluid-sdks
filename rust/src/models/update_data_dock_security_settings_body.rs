// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to update datadock security settings.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockSecuritySettingsBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub column_label_matching: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub contextual_restrictions_enabled: Option<bool>,

    /// Office hours override: "inherit", "enabled", or "disabled"
    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_override: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub read_only_mode: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rls_enabled_catalogs: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rls_enabled_schemas: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rls_enabled_tables: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub rls_label_column: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub sensitivity_enforcement: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub table_label_matching: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockSecuritySettingsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            column_label_matching: None,
            contextual_restrictions_enabled: None,
            office_hours_override: None,
            read_only_mode: None,
            rls_enabled_catalogs: None,
            rls_enabled_schemas: None,
            rls_enabled_tables: None,
            rls_label_column: None,
            sensitivity_enforcement: None,
            table_label_matching: None,
            extra: serde_json::Map::new(),
        }
    }
}
