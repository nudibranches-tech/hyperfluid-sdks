// this file is @generated
use serde::{Deserialize, Serialize};

use super::iceberg_optimize_run::IcebergOptimizeRun;

/// One page of `GET /data-containers/{data_container_id}/optimize/history`.
///
/// Same pagination contract as `PipelinesPage` (`data`/`total`/`page`/`limit`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergOptimizeRunsPage {
    /// Newest first.
    pub data: Vec<IcebergOptimizeRun>,

    /// Page size actually served.
    pub limit: i64,

    /// Zero-based page index actually served.
    pub page: i64,

    /// Every run of this catalog, ignoring `page`/`limit`.
    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergOptimizeRunsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<IcebergOptimizeRun>, limit: i64, page: i64, total: i64) -> Self {
        Self {
            data,
            limit,
            page,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
