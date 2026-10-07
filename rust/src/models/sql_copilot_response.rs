// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SqlCopilotResponse {
    /// Model that produced the SQL.
    pub model: String,

    /// Copilot commentary shown alongside the result (assumptions, caveats).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub notes: Option<String>,

    /// No SELECT-only restriction — unlike the dashboards copilot, Tiny
    /// Query is a general SQL IDE (the scheduled-queries feature is built
    /// around INSERT/CTAS rollups), and running the result is still a
    /// separate, explicit action.
    pub sql: String,

    /// Leading-keyword classification of `sql` (SELECT/INSERT/CTAS/DDL/
    /// DELETE/UPDATE/OTHER, see `detect_statement_type`) — lets the frontend
    /// hold the review popover open and flag non-SELECT output instead of
    /// silently dropping it into the editor.
    pub statement_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        model: impl Into<String>,
        sql: impl Into<String>,
        statement_type: impl Into<String>,
    ) -> Self {
        Self {
            model: model.into(),
            notes: None,
            sql: sql.into(),
            statement_type: statement_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}
