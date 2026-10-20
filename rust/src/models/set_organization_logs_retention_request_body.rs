// this file is @generated
use serde::{Deserialize, Serialize};

/// Body to set an org's per-org logs retention (ADR-0020 query-time visibility
/// clamp). `null` clears the clamp (the org sees the full global window); a
/// value must be within `1..=30` days.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct SetOrganizationLogsRetentionRequestBody {
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub logs_retention_days: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetOrganizationLogsRetentionRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            logs_retention_days: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `logs_retention_days`.
    #[must_use]
    pub fn logs_retention_days(mut self, logs_retention_days: impl Into<i32>) -> Self {
        self.logs_retention_days = Some(Some(logs_retention_days.into()));
        self
    }

    /// Sends `logs_retention_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_logs_retention_days(mut self) -> Self {
        self.logs_retention_days = Some(None);
        self
    }
}
