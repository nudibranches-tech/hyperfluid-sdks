// this file is @generated
use super::data_access_baseline::DataAccessBaseline;

/// Request to update datadock security settings.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateDataDockSecuritySettingsBody {
    pub column_label_matching: Option<Option<bool>>,

    pub contextual_restrictions_enabled: Option<Option<bool>>,

    pub data_access_baseline: Option<Option<DataAccessBaseline>>,

    /// Office hours override: "inherit", "enabled", or "disabled"
    pub office_hours_override: Option<Option<String>>,

    pub read_only_mode: Option<Option<bool>>,

    pub rls_enabled_catalogs: Option<Option<Vec<String>>>,

    pub rls_enabled_schemas: Option<Option<Vec<String>>>,

    pub rls_enabled_tables: Option<Option<Vec<String>>>,

    pub rls_label_column: Option<Option<String>>,

    pub sensitivity_enforcement: Option<Option<bool>>,

    pub table_label_matching: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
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
        self.column_label_matching = Some(Some(column_label_matching.into()));
        self
    }

    /// Sends `column_label_matching` as `null`, clearing it.
    #[must_use]
    pub fn clear_column_label_matching(mut self) -> Self {
        self.column_label_matching = Some(None);
        self
    }

    /// Sets `contextual_restrictions_enabled`.
    #[must_use]
    pub fn contextual_restrictions_enabled(
        mut self,
        contextual_restrictions_enabled: impl Into<bool>,
    ) -> Self {
        self.contextual_restrictions_enabled = Some(Some(contextual_restrictions_enabled.into()));
        self
    }

    /// Sends `contextual_restrictions_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_contextual_restrictions_enabled(mut self) -> Self {
        self.contextual_restrictions_enabled = Some(None);
        self
    }

    /// Sets `data_access_baseline`.
    #[must_use]
    pub fn data_access_baseline(
        mut self,
        data_access_baseline: impl Into<DataAccessBaseline>,
    ) -> Self {
        self.data_access_baseline = Some(Some(data_access_baseline.into()));
        self
    }

    /// Sends `data_access_baseline` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_access_baseline(mut self) -> Self {
        self.data_access_baseline = Some(None);
        self
    }

    /// Sets `office_hours_override`.
    #[must_use]
    pub fn office_hours_override(mut self, office_hours_override: impl Into<String>) -> Self {
        self.office_hours_override = Some(Some(office_hours_override.into()));
        self
    }

    /// Sends `office_hours_override` as `null`, clearing it.
    #[must_use]
    pub fn clear_office_hours_override(mut self) -> Self {
        self.office_hours_override = Some(None);
        self
    }

    /// Sets `read_only_mode`.
    #[must_use]
    pub fn read_only_mode(mut self, read_only_mode: impl Into<bool>) -> Self {
        self.read_only_mode = Some(Some(read_only_mode.into()));
        self
    }

    /// Sends `read_only_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_read_only_mode(mut self) -> Self {
        self.read_only_mode = Some(None);
        self
    }

    /// Sets `rls_enabled_catalogs`.
    #[must_use]
    pub fn rls_enabled_catalogs(mut self, rls_enabled_catalogs: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_catalogs = Some(Some(rls_enabled_catalogs.into()));
        self
    }

    /// Sends `rls_enabled_catalogs` as `null`, clearing it.
    #[must_use]
    pub fn clear_rls_enabled_catalogs(mut self) -> Self {
        self.rls_enabled_catalogs = Some(None);
        self
    }

    /// Sets `rls_enabled_schemas`.
    #[must_use]
    pub fn rls_enabled_schemas(mut self, rls_enabled_schemas: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_schemas = Some(Some(rls_enabled_schemas.into()));
        self
    }

    /// Sends `rls_enabled_schemas` as `null`, clearing it.
    #[must_use]
    pub fn clear_rls_enabled_schemas(mut self) -> Self {
        self.rls_enabled_schemas = Some(None);
        self
    }

    /// Sets `rls_enabled_tables`.
    #[must_use]
    pub fn rls_enabled_tables(mut self, rls_enabled_tables: impl Into<Vec<String>>) -> Self {
        self.rls_enabled_tables = Some(Some(rls_enabled_tables.into()));
        self
    }

    /// Sends `rls_enabled_tables` as `null`, clearing it.
    #[must_use]
    pub fn clear_rls_enabled_tables(mut self) -> Self {
        self.rls_enabled_tables = Some(None);
        self
    }

    /// Sets `rls_label_column`.
    #[must_use]
    pub fn rls_label_column(mut self, rls_label_column: impl Into<String>) -> Self {
        self.rls_label_column = Some(Some(rls_label_column.into()));
        self
    }

    /// Sends `rls_label_column` as `null`, clearing it.
    #[must_use]
    pub fn clear_rls_label_column(mut self) -> Self {
        self.rls_label_column = Some(None);
        self
    }

    /// Sets `sensitivity_enforcement`.
    #[must_use]
    pub fn sensitivity_enforcement(mut self, sensitivity_enforcement: impl Into<bool>) -> Self {
        self.sensitivity_enforcement = Some(Some(sensitivity_enforcement.into()));
        self
    }

    /// Sends `sensitivity_enforcement` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity_enforcement(mut self) -> Self {
        self.sensitivity_enforcement = Some(None);
        self
    }

    /// Sets `table_label_matching`.
    #[must_use]
    pub fn table_label_matching(mut self, table_label_matching: impl Into<bool>) -> Self {
        self.table_label_matching = Some(Some(table_label_matching.into()));
        self
    }

    /// Sends `table_label_matching` as `null`, clearing it.
    #[must_use]
    pub fn clear_table_label_matching(mut self) -> Self {
        self.table_label_matching = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateDataDockSecuritySettingsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("column_label_matching")?;
        let field_1 = fields.nullable("contextual_restrictions_enabled")?;
        let field_2 = fields.nullable("data_access_baseline")?;
        let field_3 = fields.nullable("office_hours_override")?;
        let field_4 = fields.nullable("read_only_mode")?;
        let field_5 = fields.nullable("rls_enabled_catalogs")?;
        let field_6 = fields.nullable("rls_enabled_schemas")?;
        let field_7 = fields.nullable("rls_enabled_tables")?;
        let field_8 = fields.nullable("rls_label_column")?;
        let field_9 = fields.nullable("sensitivity_enforcement")?;
        let field_10 = fields.nullable("table_label_matching")?;
        let rest = fields.rest()?;
        Ok(Self {
            column_label_matching: field_0,
            contextual_restrictions_enabled: field_1,
            data_access_baseline: field_2,
            office_hours_override: field_3,
            read_only_mode: field_4,
            rls_enabled_catalogs: field_5,
            rls_enabled_schemas: field_6,
            rls_enabled_tables: field_7,
            rls_label_column: field_8,
            sensitivity_enforcement: field_9,
            table_label_matching: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDataDockSecuritySettingsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "column_label_matching", &self.column_label_matching)?;
        crate::models::codec::put_some(
            out,
            "contextual_restrictions_enabled",
            &self.contextual_restrictions_enabled,
        )?;
        crate::models::codec::put_some(out, "data_access_baseline", &self.data_access_baseline)?;
        crate::models::codec::put_some(out, "office_hours_override", &self.office_hours_override)?;
        crate::models::codec::put_some(out, "read_only_mode", &self.read_only_mode)?;
        crate::models::codec::put_some(out, "rls_enabled_catalogs", &self.rls_enabled_catalogs)?;
        crate::models::codec::put_some(out, "rls_enabled_schemas", &self.rls_enabled_schemas)?;
        crate::models::codec::put_some(out, "rls_enabled_tables", &self.rls_enabled_tables)?;
        crate::models::codec::put_some(out, "rls_label_column", &self.rls_label_column)?;
        crate::models::codec::put_some(
            out,
            "sensitivity_enforcement",
            &self.sensitivity_enforcement,
        )?;
        crate::models::codec::put_some(out, "table_label_matching", &self.table_label_matching)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDataDockSecuritySettingsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDataDockSecuritySettingsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
