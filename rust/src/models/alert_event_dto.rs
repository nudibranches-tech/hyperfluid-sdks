// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AlertEventDto {
    pub fired_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub last_notified_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolved_at: Option<chrono::DateTime<chrono::Utc>>,

    pub resource_id: String,

    pub resource_name: String,

    pub severity: String,

    pub signal: String,

    pub status: String,

    pub value_pct: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertEventDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        fired_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        resource_id: impl Into<String>,
        resource_name: impl Into<String>,
        severity: impl Into<String>,
        signal: impl Into<String>,
        status: impl Into<String>,
        value_pct: f64,
    ) -> Self {
        Self {
            fired_at,
            id,
            last_notified_at: None,
            resolved_at: None,
            resource_id: resource_id.into(),
            resource_name: resource_name.into(),
            severity: severity.into(),
            signal: signal.into(),
            status: status.into(),
            value_pct,
            extra: serde_json::Map::new(),
        }
    }
}
