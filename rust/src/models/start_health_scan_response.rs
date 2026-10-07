// this file is @generated
use serde::{Deserialize, Serialize};

use super::iceberg_health_scan::IcebergHealthScan;

/// Result of asking for a sweep.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct StartHealthScanResponse {
    pub scan: IcebergHealthScan,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StartHealthScanResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(scan: IcebergHealthScan) -> Self {
        Self {
            scan,
            extra: serde_json::Map::new(),
        }
    }
}
