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

    /// Sets `refresh_interval_seconds`.
    #[must_use]
    pub fn refresh_interval_seconds(mut self, refresh_interval_seconds: impl Into<i32>) -> Self {
        self.refresh_interval_seconds = Some(refresh_interval_seconds.into());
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
