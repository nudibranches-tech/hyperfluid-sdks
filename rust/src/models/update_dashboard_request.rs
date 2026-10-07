// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    dashboard_status::DashboardStatus, dashboard_variable::DashboardVariable,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateDashboardRequest {
    /// Attach the dashboard to a Container App (issue #4727). Omit to leave
    /// unchanged; like the refresh interval, it cannot be cleared through this
    /// request.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    /// Set to `Some(None)` semantics via a sentinel is avoided — send the new
    /// interval, or omit to leave unchanged (issue #2958).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub refresh_interval_seconds: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub status: Option<DashboardStatus>,

    /// Full replacement of the variable list when present (issue #2948).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub variables: Option<Vec<DashboardVariable>>,

    /// Full replacement of the widget list when present (the spec is one
    /// document; partial widget patches are a client-side concern).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub widgets: Option<Vec<DashboardWidget>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDashboardRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            container_app_id: None,
            description: None,
            name: None,
            refresh_interval_seconds: None,
            status: None,
            variables: None,
            widgets: None,
            extra: serde_json::Map::new(),
        }
    }
}
