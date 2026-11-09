// this file is @generated

/// A dashboard-level filter (issue #2948). Its value is substituted into
/// widget SQL wherever `{{name}}` appears; substitution happens client-side
/// with typed escaping, and Bifrost's SELECT-only validator is the security
/// backstop (a value that tries to inject non-SELECT is rejected at execution).
#[derive(Clone, Debug, PartialEq)]
pub struct DashboardVariable {
    /// Default value (string form; date_range is "start,end").
    pub default: Option<String>,

    /// Human label for the filter bar.
    pub label: Option<String>,

    /// Placeholder name; `{{name}}` in widget SQL is replaced by the value.
    pub name: String,

    /// For `select`: a SELECT returning one column of options.
    pub options_sql: Option<String>,

    /// "text" | "number" | "date" | "date_range" | "select".
    pub var_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardVariable {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, var_type: impl Into<String>) -> Self {
        Self {
            default: None,
            label: None,
            name: name.into(),
            options_sql: None,
            var_type: var_type.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default`.
    #[must_use]
    pub fn default(mut self, default: impl Into<String>) -> Self {
        self.default = Some(default.into());
        self
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(label.into());
        self
    }

    /// Sets `options_sql`.
    #[must_use]
    pub fn options_sql(mut self, options_sql: impl Into<String>) -> Self {
        self.options_sql = Some(options_sql.into());
        self
    }
}

impl crate::models::codec::Decode for DashboardVariable {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("default")?;
        let field_1 = fields.optional("label")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("options_sql")?;
        let field_4 = fields.required("var_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            default: field_0,
            label: field_1,
            name: field_2,
            options_sql: field_3,
            var_type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DashboardVariable {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default", &self.default)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "options_sql", &self.options_sql)?;
        out.put("var_type", &self.var_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DashboardVariable {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DashboardVariable {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
