// this file is @generated
use super::data_access_baseline::DataAccessBaseline;

/// Response for effective security settings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EffectiveSecuritySettingsResponse {
    pub column_label_matching: bool,

    pub contextual_restrictions_enabled: bool,

    pub data_access_baseline: DataAccessBaseline,

    pub office_hours_enabled: bool,

    pub office_hours_end_utc: Option<String>,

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
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EffectiveSecuritySettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        column_label_matching: bool,
        contextual_restrictions_enabled: bool,
        data_access_baseline: impl Into<DataAccessBaseline>,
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
            data_access_baseline: data_access_baseline.into(),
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

impl crate::models::codec::Decode for EffectiveSecuritySettingsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("column_label_matching")?;
        let field_1 = fields.required("contextual_restrictions_enabled")?;
        let field_2 = fields.required("data_access_baseline")?;
        let field_3 = fields.required("office_hours_enabled")?;
        let field_4 = fields.optional("office_hours_end_utc")?;
        let field_5 = fields.optional("office_hours_start_utc")?;
        let field_6 = fields.required("read_only_mode")?;
        let field_7 = fields.required("rls_enabled_catalogs")?;
        let field_8 = fields.required("rls_enabled_schemas")?;
        let field_9 = fields.required("rls_enabled_tables")?;
        let field_10 = fields.required("rls_label_column")?;
        let field_11 = fields.required("sensitivity_enforcement")?;
        let field_12 = fields.required("table_label_matching")?;
        let field_13 = fields.required("zero_trust_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            column_label_matching: field_0,
            contextual_restrictions_enabled: field_1,
            data_access_baseline: field_2,
            office_hours_enabled: field_3,
            office_hours_end_utc: field_4,
            office_hours_start_utc: field_5,
            read_only_mode: field_6,
            rls_enabled_catalogs: field_7,
            rls_enabled_schemas: field_8,
            rls_enabled_tables: field_9,
            rls_label_column: field_10,
            sensitivity_enforcement: field_11,
            table_label_matching: field_12,
            zero_trust_mode: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EffectiveSecuritySettingsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("column_label_matching", &self.column_label_matching)?;
        out.put(
            "contextual_restrictions_enabled",
            &self.contextual_restrictions_enabled,
        )?;
        out.put("data_access_baseline", &self.data_access_baseline)?;
        out.put("office_hours_enabled", &self.office_hours_enabled)?;
        crate::models::codec::put_some(out, "office_hours_end_utc", &self.office_hours_end_utc)?;
        crate::models::codec::put_some(
            out,
            "office_hours_start_utc",
            &self.office_hours_start_utc,
        )?;
        out.put("read_only_mode", &self.read_only_mode)?;
        out.put("rls_enabled_catalogs", &self.rls_enabled_catalogs)?;
        out.put("rls_enabled_schemas", &self.rls_enabled_schemas)?;
        out.put("rls_enabled_tables", &self.rls_enabled_tables)?;
        out.put("rls_label_column", &self.rls_label_column)?;
        out.put("sensitivity_enforcement", &self.sensitivity_enforcement)?;
        out.put("table_label_matching", &self.table_label_matching)?;
        out.put("zero_trust_mode", &self.zero_trust_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EffectiveSecuritySettingsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EffectiveSecuritySettingsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
