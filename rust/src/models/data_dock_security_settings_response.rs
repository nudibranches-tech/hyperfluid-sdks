// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_access_baseline::DataAccessBaseline;

/// Response for datadock security settings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockSecuritySettingsResponse {
    pub column_label_matching: bool,

    pub contextual_restrictions_enabled: bool,

    pub created_at: chrono::DateTime<chrono::Utc>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_access_baseline: Option<DataAccessBaseline>,

    pub data_dock_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_enabled: Option<bool>,

    pub read_only_mode: bool,

    pub rls_enabled_catalogs: Vec<String>,

    pub rls_enabled_schemas: Vec<String>,

    pub rls_enabled_tables: Vec<String>,

    pub rls_label_column: String,

    pub sensitivity_enforcement: bool,

    pub table_label_matching: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockSecuritySettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column_label_matching: bool,
        contextual_restrictions_enabled: bool,
        created_at: chrono::DateTime<chrono::Utc>,
        data_dock_id: uuid::Uuid,
        read_only_mode: bool,
        rls_enabled_catalogs: Vec<String>,
        rls_enabled_schemas: Vec<String>,
        rls_enabled_tables: Vec<String>,
        rls_label_column: impl Into<String>,
        sensitivity_enforcement: bool,
        table_label_matching: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            column_label_matching,
            contextual_restrictions_enabled,
            created_at,
            data_access_baseline: None,
            data_dock_id,
            office_hours_enabled: None,
            read_only_mode,
            rls_enabled_catalogs,
            rls_enabled_schemas,
            rls_enabled_tables,
            rls_label_column: rls_label_column.into(),
            sensitivity_enforcement,
            table_label_matching,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
