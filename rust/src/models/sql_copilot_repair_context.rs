// this file is @generated
use serde::{Deserialize, Serialize};

/// Carries a previously-generated SQL statement back to the model along with
/// why it didn't validate, so the copilot can fix it instead of starting
/// over. Constructed by the handler (not the frontend) when a first
/// generation fails `TinyQueryService::validate_sql` — there is no
/// user-facing "fix it" trigger yet, unlike the dashboards copilot's repair
/// mode, but the shape mirrors it so one is a small addition later.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SqlCopilotRepairContext {
    pub error: String,

    pub sql: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotRepairContext {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(error: impl Into<String>, sql: impl Into<String>) -> Self {
        Self {
            error: error.into(),
            sql: sql.into(),
            extra: serde_json::Map::new(),
        }
    }
}
