// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    bifrost_top_row_dto::BifrostTopRowDto, metrics_range::MetricsRange, top_dimension::TopDimension,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostTopResponse {
    pub dimension: TopDimension,

    pub end: i64,

    pub range: MetricsRange,

    pub rows: Vec<BifrostTopRowDto>,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTopResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dimension: TopDimension,
        end: i64,
        range: MetricsRange,
        rows: Vec<BifrostTopRowDto>,
        start: i64,
    ) -> Self {
        Self {
            dimension,
            end,
            range,
            rows,
            start,
            extra: serde_json::Map::new(),
        }
    }
}
