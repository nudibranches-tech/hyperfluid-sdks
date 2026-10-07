// this file is @generated
use serde::{Deserialize, Serialize};

use super::{bifrost_event_dto::BifrostEventDto, metrics_range::MetricsRange};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BifrostEventsResponse {
    pub end: i64,

    pub events: Vec<BifrostEventDto>,

    /// Opaque cursor for the next page; `None` when this was the last page.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub next_cursor: Option<String>,

    pub range: MetricsRange,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostEventsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(end: i64, events: Vec<BifrostEventDto>, range: MetricsRange, start: i64) -> Self {
        Self {
            end,
            events,
            next_cursor: None,
            range,
            start,
            extra: serde_json::Map::new(),
        }
    }
}
