// this file is @generated
use serde::{Deserialize, Serialize};

/// A dashboard-level filter (issue #2948). Its value is substituted into
/// widget SQL wherever `{{name}}` appears; substitution happens client-side
/// with typed escaping, and Bifrost's SELECT-only validator is the security
/// backstop (a value that tries to inject non-SELECT is rejected at execution).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DashboardVariable {
    /// Default value (string form; date_range is "start,end").
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default: Option<String>,

    /// Human label for the filter bar.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub label: Option<String>,

    /// Placeholder name; `{{name}}` in widget SQL is replaced by the value.
    pub name: String,

    /// For `select`: a SELECT returning one column of options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub options_sql: Option<String>,

    /// "text" | "number" | "date" | "date_range" | "select".
    pub var_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
