// this file is @generated
use serde::{Deserialize, Serialize};

use super::{metric_series_dto::MetricSeriesDto, panel_kind::PanelKind, unit::Unit};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct MetricPanelDto {
    pub id: String,

    pub kind: PanelKind,

    pub series: Vec<MetricSeriesDto>,

    pub title: String,

    pub unit: Unit,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetricPanelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: PanelKind,
        series: Vec<MetricSeriesDto>,
        title: impl Into<String>,
        unit: Unit,
    ) -> Self {
        Self {
            id: id.into(),
            kind,
            series,
            title: title.into(),
            unit,
            extra: serde_json::Map::new(),
        }
    }
}
