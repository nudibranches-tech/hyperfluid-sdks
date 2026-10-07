// this file is @generated
use serde::{Deserialize, Serialize};

use super::dashboard_widget::DashboardWidget;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CopilotRepairContext {
    /// The execution error surfaced by Bifrost/Trino.
    pub error: String,

    pub widget: DashboardWidget,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotRepairContext {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(error: impl Into<String>, widget: DashboardWidget) -> Self {
        Self {
            error: error.into(),
            widget,
            extra: serde_json::Map::new(),
        }
    }
}
