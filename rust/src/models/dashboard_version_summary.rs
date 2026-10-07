// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DashboardVersionSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub name: String,

    pub version_no: i32,

    pub widget_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardVersionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        name: impl Into<String>,
        version_no: i32,
        widget_count: i64,
    ) -> Self {
        Self {
            created_at,
            created_by,
            name: name.into(),
            version_no,
            widget_count,
            extra: serde_json::Map::new(),
        }
    }
}
