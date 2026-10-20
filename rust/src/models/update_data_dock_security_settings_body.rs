// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_access_baseline::DataAccessBaseline;

/// Request to update datadock security settings.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDataDockSecuritySettingsBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub column_label_matching: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub contextual_restrictions_enabled: Option<bool>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_access_baseline: Option<DataAccessBaseline>,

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
            data_access_baseline: None,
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

    /// Sets `column_label_matching`.
    #[must_use]
    pub fn column_label_matching(mut self, column_label_matching: impl Into<bool>) -> Self {
        self.column_label_matching = Some(column_label_matching.into());
        self
    }

    /// Sets `contextual_restrictions_enabled`.
    #[must_use]
    pub fn contextual_restrictions_enabled(
        mut self,
        contextual_restrictions_enabled: impl Into<bool>,
    ) -> Self {
        self.contextual_restrictions_enabled = Some(contextual_restrictions_enabled.into());
        self
    }

    /// Sets `data_access_baseline`.
    #[must_use]
    pub fn data_access_baseline(
        mut self,
        data_access_baseline: impl Into<DataAccessBaseline>,
    ) -> Self {
        self.data_access_baseline = Some(data_access_baseline.into());
        self
    }

    /// Sets `office_hours_override`.
    #[must_use]
    pub fn office_hours_override(mut self, office_hours_override: impl Into<String>) -> Self {
        self.office_hours_override = Some(office_hours_override.into());
        self
    }

    /// Sets `read_only_mode`.
    #[must_use]
    pub fn read_only_mode(mut self, read_only_mode: impl Into<bool>) -> Self {
        self.read_only_mode = Some(read_only_mode.into());
        self
    }

    /// Sets `rls_enabled_catalogs`.
    #[must_use]
    pub fn rls_enabled_catalogs(mut self, rls_enabled_catalogs: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_catalogs = Some(rls_enabled_catalogs.into());
        self
    }

    /// Sets `rls_enabled_schemas`.
    #[must_use]
    pub fn rls_enabled_schemas(mut self, rls_enabled_schemas: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_schemas = Some(rls_enabled_schemas.into());
        self
    }

    /// Sets `rls_enabled_tables`.
    #[must_use]
    pub fn rls_enabled_tables(mut self, rls_enabled_tables: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_tables = Some(rls_enabled_tables.into());
        self
    }

    /// Sets `rls_label_column`.
    #[must_use]
    pub fn rls_label_column(mut self, rls_label_column: impl Into<String>) -> Self {
        self.rls_label_column = Some(rls_label_column.into());
        self
    }

    /// Sets `sensitivity_enforcement`.
    #[must_use]
    pub fn sensitivity_enforcement(mut self, sensitivity_enforcement: impl Into<bool>) -> Self {
        self.sensitivity_enforcement = Some(sensitivity_enforcement.into());
        self
    }

    /// Sets `table_label_matching`.
    #[must_use]
    pub fn table_label_matching(mut self, table_label_matching: impl Into<bool>) -> Self {
        self.table_label_matching = Some(table_label_matching.into());
        self
    }
}
