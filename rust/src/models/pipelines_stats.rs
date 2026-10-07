// this file is @generated
use serde::{Deserialize, Serialize};

use super::{pipeline_response_data::PipelineResponseData, pipeline_type_count::PipelineTypeCount};

/// Response for `GET /organizations/{organization_id}/pipelines/stats` — every
/// number the pipelines overview page needs, aggregated in SQL rather than
/// derived client-side from a fetched page of rows (which silently undercounts
/// past the list endpoint's page-size ceiling).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelinesStats {
    /// Pipelines currently scheduling runs (`suspended = false`).
    pub active: i64,

    /// Per-type counts, most common type first.
    pub by_type: Vec<PipelineTypeCount>,

    /// The most recently created pipelines, newest first. Capped at 6 to match
    /// `RECENT_LIMIT` in the console's `pipelines/overview.tsx`.
    pub recent: Vec<PipelineResponseData>,

    /// Pipelines with no new scheduled runs (`suspended = true`).
    pub suspended: i64,

    /// Total pipelines matching the request's scope, across every type and
    /// suspend state.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelinesStats {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active: i64,
        by_type: Vec<PipelineTypeCount>,
        recent: Vec<PipelineResponseData>,
        suspended: i64,
        total: i64,
    ) -> Self {
        Self {
            active,
            by_type,
            recent,
            suspended,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
