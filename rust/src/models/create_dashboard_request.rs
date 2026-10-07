// this file is @generated
use serde::{Deserialize, Serialize};

use super::{dashboard_variable::DashboardVariable, dashboard_widget::DashboardWidget};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDashboardRequest {
    /// Attach the dashboard to a Container App of the same organization and
    /// Harbor (issue #4727).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub refresh_interval_seconds: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub variables: Option<Vec<DashboardVariable>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub widgets: Option<Vec<DashboardWidget>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDashboardRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            container_app_id: None,
            description: None,
            name: name.into(),
            refresh_interval_seconds: None,
            variables: None,
            widgets: None,
            extra: serde_json::Map::new(),
        }
    }
}
