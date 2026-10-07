// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    dashboard_status::DashboardStatus, dashboard_variable::DashboardVariable,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Dashboard {
    /// The Container App this dashboard belongs to, when it charts its custom
    /// metrics (issue #4727).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Auto-refresh cadence in seconds; `None` = manual only (issue #2958).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub refresh_interval_seconds: Option<i32>,

    pub spec_version: i32,

    pub status: DashboardStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Dashboard-level filters (issue #2948).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub variables: Option<Vec<DashboardVariable>>,

    pub widgets: Vec<DashboardWidget>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Dashboard {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        spec_version: i32,
        status: DashboardStatus,
        updated_at: chrono::DateTime<chrono::Utc>,
        widgets: Vec<DashboardWidget>,
    ) -> Self {
        Self {
            container_app_id: None,
            created_at,
            created_by,
            description: None,
            harbor_id: None,
            id,
            name: name.into(),
            organization_id,
            refresh_interval_seconds: None,
            spec_version,
            status,
            updated_at,
            variables: None,
            widgets,
            extra: serde_json::Map::new(),
        }
    }
}
