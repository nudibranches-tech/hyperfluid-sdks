// this file is @generated
use serde::{Deserialize, Serialize};

use super::dashboard_status::DashboardStatus;

/// List-item projection — widgets omitted so the list page stays light.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DashboardSummary {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    /// Set on trash listings only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub status: DashboardStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub widget_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        status: DashboardStatus,
        updated_at: chrono::DateTime<chrono::Utc>,
        widget_count: i64,
    ) -> Self {
        Self {
            container_app_id: None,
            created_at,
            created_by,
            deleted_at: None,
            description: None,
            harbor_id: None,
            id,
            name: name.into(),
            organization_id,
            status,
            updated_at,
            widget_count,
            extra: serde_json::Map::new(),
        }
    }
}
