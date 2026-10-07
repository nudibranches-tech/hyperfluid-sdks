// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    health_thresholds::HealthThresholds, iceberg_health_summary::IcebergHealthSummary,
    iceberg_table_health::IcebergTableHealth,
};

/// The health list, plus the verdict of the catalog as a whole.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct IcebergHealthReport {
    pub summary: IcebergHealthSummary,

    /// Worst first, then stalest — the order someone reading top-down wants.
    pub tables: Vec<IcebergTableHealth>,

    pub thresholds: HealthThresholds,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IcebergHealthReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        summary: IcebergHealthSummary,
        tables: Vec<IcebergTableHealth>,
        thresholds: HealthThresholds,
    ) -> Self {
        Self {
            summary,
            tables,
            thresholds,
            extra: serde_json::Map::new(),
        }
    }
}
