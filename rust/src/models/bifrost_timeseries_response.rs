// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    bifrost_timeseries_point_dto::BifrostTimeseriesPointDto, metrics_range::MetricsRange,
    timeseries_metric::TimeseriesMetric,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostTimeseriesResponse {
    pub end: i64,

    pub metric: TimeseriesMetric,

    pub points: Vec<BifrostTimeseriesPointDto>,

    pub range: MetricsRange,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTimeseriesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        metric: TimeseriesMetric,
        points: Vec<BifrostTimeseriesPointDto>,
        range: MetricsRange,
        start: i64,
    ) -> Self {
        Self {
            end,
            metric,
            points,
            range,
            start,
            extra: serde_json::Map::new(),
        }
    }
}
