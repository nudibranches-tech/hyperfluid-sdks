// this file is @generated
use serde::{Deserialize, Serialize};

/// A single volume-histogram bucket — a line count for one fixed time bucket.
/// Powers the logs explorer's volume-over-time bar chart above the entries
/// (ADR-0020). Unlike the sources facet, the histogram DOES reflect the active
/// search/level/pod/container filters and the query window.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HistogramBucketDto {
    /// Number of matching log lines in this bucket.
    pub count: i64,

    /// Bucket start (unix epoch seconds).
    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HistogramBucketDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, ts: i64) -> Self {
        Self {
            count,
            ts,
            extra: serde_json::Map::new(),
        }
    }
}
