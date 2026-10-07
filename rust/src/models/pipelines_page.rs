// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_response_data::PipelineResponseData;

/// One page of `GET /organizations/{organization_id}/pipelines`.
///
/// Shape mirrors `ManagedPostgresqlBackupsPage` (`data`/`total`/`page`/`limit`) —
/// same pagination contract, different resource.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelinesPage {
    pub data: Vec<PipelineResponseData>,

    /// Page size actually served.
    pub limit: i64,

    /// Zero-based page index actually served.
    pub page: i64,

    /// Total rows matching the filters, ignoring `page`/`limit` — for the
    /// caller to compute page count.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelinesPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<PipelineResponseData>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
