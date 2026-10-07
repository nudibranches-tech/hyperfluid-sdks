// this file is @generated
use serde::{Deserialize, Serialize};

use super::widget_chart::WidgetChart;

/// A widget proposal: everything but id/layout, which the client assigns when
/// the user pins it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CopilotWidgetProposal {
    pub chart: WidgetChart,

    pub data_dock_id: uuid::Uuid,

    pub sql: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotWidgetProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        chart: WidgetChart,
        data_dock_id: uuid::Uuid,
        sql: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            chart,
            data_dock_id,
            sql: sql.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}
