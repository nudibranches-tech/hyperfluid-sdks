// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    copilot_repair_context::CopilotRepairContext, copilot_turn::CopilotTurn,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopilotGenerateRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub current_widget: Option<DashboardWidget>,

    /// Data Dock whose schema grounds the generation.
    pub data_dock_id: uuid::Uuid,

    /// Titles of widgets already on the dashboard, so the copilot avoids
    /// duplicates and builds complementary ones (issue #2955).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub existing_widget_titles: Option<Vec<String>>,

    /// Prior conversation turns for context (issue #2955). Bounded server-side.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub history: Option<Vec<CopilotTurn>>,

    /// Model override; defaults to the platform's generation model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// The user's natural-language ask ("bed occupancy by service, monthly").
    /// May be empty when `repair` drives the request.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub prompt: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub repair: Option<CopilotRepairContext>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotGenerateRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid) -> Self {
        Self {
            current_widget: None,
            data_dock_id,
            existing_widget_titles: None,
            history: None,
            model: None,
            prompt: None,
            repair: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `current_widget`.
    #[must_use]
    pub fn current_widget(mut self, current_widget: impl Into<DashboardWidget>) -> Self {
        self.current_widget = Some(current_widget.into());
        self
    }

    /// Sets `existing_widget_titles`.
    #[must_use]
    pub fn existing_widget_titles(
        mut self,
        existing_widget_titles: impl Into<Vec<String>>,
    ) -> Self {
        self.existing_widget_titles = Some(existing_widget_titles.into());
        self
    }

    /// Sets `history`.
    #[must_use]
    pub fn history(mut self, history: impl Into<Vec<CopilotTurn>>) -> Self {
        self.history = Some(history.into());
        self
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(model.into());
        self
    }

    /// Sets `prompt`.
    #[must_use]
    pub fn prompt(mut self, prompt: impl Into<String>) -> Self {
        self.prompt = Some(prompt.into());
        self
    }

    /// Sets `repair`.
    #[must_use]
    pub fn repair(mut self, repair: impl Into<CopilotRepairContext>) -> Self {
        self.repair = Some(repair.into());
        self
    }
}
