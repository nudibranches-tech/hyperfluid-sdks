// this file is @generated
use serde::{Deserialize, Serialize};

use super::{widget_chart::WidgetChart, widget_layout::WidgetLayout};

/// A widget takes its data from exactly one source (text widgets, which carry
/// markdown only, from none):
/// - SQL: `data_dock_id` + `sql`, run through Bifrost as the viewer;
/// - app metrics: `container_app_id` + `promql`, run against the app's own
///   custom metrics through the tenant-scoped monitoring API (ADR-0051).
///
/// The source is a set of optional fields rather than a tagged enum so every
/// widget already stored in `dashboards.widgets` (top-level `data_dock_id` and
/// `sql`) deserialises untouched, with no migration and no `#[serde(untagged)]`
/// fallback. [`DashboardWidget::source`] gives the typed view; `spec.rs`
/// enforces "exactly one source" on save.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct DashboardWidget {
    pub chart: WidgetChart,

    /// Metrics source: the Container App whose custom metrics the widget
    /// charts. Must belong to the dashboard's organization and Harbor.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub container_app_id: Option<uuid::Uuid>,

    /// SQL source: the Data Dock the widget's SQL runs against (via Bifrost,
    /// as the viewer). Absent on metrics and text widgets.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub layout: WidgetLayout,

    /// Metrics source: a PromQL expression (at most 2000 characters), confined
    /// server-side to the app's own series.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub promql: Option<String>,

    /// SQL source: a single SELECT statement (Trino SQL). Validated at save AND
    /// at execution — the widget of a shared dashboard must never run writes.
    /// Empty on metrics and text widgets.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sql: Option<String>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardWidget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        chart: WidgetChart,
        id: uuid::Uuid,
        layout: WidgetLayout,
        title: impl Into<String>,
    ) -> Self {
        Self {
            chart,
            container_app_id: None,
            data_dock_id: None,
            id,
            layout,
            promql: None,
            sql: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `container_app_id`.
    #[must_use]
    pub fn container_app_id(mut self, container_app_id: impl Into<uuid::Uuid>) -> Self {
        self.container_app_id = Some(container_app_id.into());
        self
    }

    /// Sets `data_dock_id`.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(data_dock_id.into());
        self
    }

    /// Sets `promql`.
    #[must_use]
    pub fn promql(mut self, promql: impl Into<String>) -> Self {
        self.promql = Some(promql.into());
        self
    }

    /// Sets `sql`.
    #[must_use]
    pub fn sql(mut self, sql: impl Into<String>) -> Self {
        self.sql = Some(sql.into());
        self
    }
}
