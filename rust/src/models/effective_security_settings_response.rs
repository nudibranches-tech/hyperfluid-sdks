// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_access_baseline::DataAccessBaseline;

/// Response for effective security settings.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct EffectiveSecuritySettingsResponse {
    pub column_label_matching: bool,

    pub contextual_restrictions_enabled: bool,

    pub data_access_baseline: DataAccessBaseline,

    pub office_hours_enabled: bool,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_end_utc: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub office_hours_start_utc: Option<String>,

    pub read_only_mode: bool,

    pub rls_enabled_catalogs: Vec<String>,

    pub rls_enabled_schemas: Vec<String>,

    pub rls_enabled_tables: Vec<String>,

    pub rls_label_column: String,

    pub sensitivity_enforcement: bool,

    pub table_label_matching: bool,

    pub zero_trust_mode: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EffectiveSecuritySettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column_label_matching: bool,
        contextual_restrictions_enabled: bool,
        data_access_baseline: DataAccessBaseline,
        office_hours_enabled: bool,
        read_only_mode: bool,
        rls_enabled_catalogs: Vec<String>,
        rls_enabled_schemas: Vec<String>,
        rls_enabled_tables: Vec<String>,
        rls_label_column: impl Into<String>,
        sensitivity_enforcement: bool,
        table_label_matching: bool,
        zero_trust_mode: bool,
    ) -> Self {
        Self {
            column_label_matching,
            contextual_restrictions_enabled,
            data_access_baseline,
            office_hours_enabled,
            office_hours_end_utc: None,
            office_hours_start_utc: None,
            read_only_mode,
            rls_enabled_catalogs,
            rls_enabled_schemas,
            rls_enabled_tables,
            rls_label_column: rls_label_column.into(),
            sensitivity_enforcement,
            table_label_matching,
            zero_trust_mode,
            extra: serde_json::Map::new(),
        }
    }
}
