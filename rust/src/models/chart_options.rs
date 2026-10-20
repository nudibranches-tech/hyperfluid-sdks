// this file is @generated
use serde::{Deserialize, Serialize};

use super::{kpi_threshold::KpiThreshold, value_format::ValueFormat};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct ChartOptions {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub format: Option<ValueFormat>,

    /// Show the legend (default true when there is more than one series).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub legend: Option<bool>,

    /// Stack the y series instead of grouping them.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stacked: Option<bool>,

    /// Target line drawn on cartesian charts (issue #2959).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub target: Option<f64>,

    /// Markdown body for a `text` widget (issue #2959).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub text: Option<String>,

    /// KPI thresholds for a `stat` widget, ascending by `at` (issue #2959).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub thresholds: Option<Vec<KpiThreshold>>,

    /// Unit suffix rendered next to values (e.g. "€", "ms", "%").
    #[serde(skip_serializing_if = "Option::is_none")]
    pub unit: Option<String>,

    /// Treat the x column as time (temporal axis formatting).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x_is_time: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChartOptions {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            format: None,
            legend: None,
            stacked: None,
            target: None,
            text: None,
            thresholds: None,
            unit: None,
            x_is_time: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `format`.
    #[must_use]
    pub fn format(mut self, format: impl Into<ValueFormat>) -> Self {
        self.format = Some(format.into());
        self
    }

    /// Sets `legend`.
    #[must_use]
    pub fn legend(mut self, legend: impl Into<bool>) -> Self {
        self.legend = Some(legend.into());
        self
    }

    /// Sets `stacked`.
    #[must_use]
    pub fn stacked(mut self, stacked: impl Into<bool>) -> Self {
        self.stacked = Some(stacked.into());
        self
    }

    /// Sets `target`.
    #[must_use]
    pub fn target(mut self, target: impl Into<f64>) -> Self {
        self.target = Some(target.into());
        self
    }

    /// Sets `text`.
    #[must_use]
    pub fn text(mut self, text: impl Into<String>) -> Self {
        self.text = Some(text.into());
        self
    }

    /// Sets `thresholds`.
    #[must_use]
    pub fn thresholds(mut self, thresholds: impl Into<Vec<KpiThreshold>>) -> Self {
        self.thresholds = Some(thresholds.into());
        self
    }

    /// Sets `unit`.
    #[must_use]
    pub fn unit(mut self, unit: impl Into<String>) -> Self {
        self.unit = Some(unit.into());
        self
    }

    /// Sets `x_is_time`.
    #[must_use]
    pub fn x_is_time(mut self, x_is_time: impl Into<bool>) -> Self {
        self.x_is_time = Some(x_is_time.into());
        self
    }
}
