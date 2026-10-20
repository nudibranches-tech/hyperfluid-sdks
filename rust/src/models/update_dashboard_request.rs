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

    /// Sets `container_app_id`.
    #[must_use]
    pub fn container_app_id(mut self, container_app_id: impl Into<uuid::Uuid>) -> Self {
        self.container_app_id = Some(container_app_id.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }

    /// Sets `refresh_interval_seconds`.
    #[must_use]
    pub fn refresh_interval_seconds(mut self, refresh_interval_seconds: impl Into<i32>) -> Self {
        self.refresh_interval_seconds = Some(refresh_interval_seconds.into());
        self
    }

    /// Sets `status`.
    #[must_use]
    pub fn status(mut self, status: impl Into<DashboardStatus>) -> Self {
        self.status = Some(status.into());
        self
    }

    /// Sets `variables`.
    #[must_use]
    pub fn variables(mut self, variables: impl Into<Vec<DashboardVariable>>) -> Self {
        self.variables = Some(variables.into());
        self
    }

    /// Sets `widgets`.
    #[must_use]
    pub fn widgets(mut self, widgets: impl Into<Vec<DashboardWidget>>) -> Self {
        self.widgets = Some(widgets.into());
        self
    }
}
