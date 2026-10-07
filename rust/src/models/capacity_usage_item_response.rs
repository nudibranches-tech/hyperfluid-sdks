// this file is @generated
use serde::{Deserialize, Serialize};

use super::{quota_capacity_dimension::QuotaCapacityDimension, quota_status::QuotaStatus};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CapacityUsageItemResponse {
    pub current: i64,

    pub dimension: QuotaCapacityDimension,

    pub limit: i64,

    /// Usage percentage (0-100+) based on post-admission value (current + requested),
    /// or -1 if unlimited (limit < 0).
    pub percentage: f64,

    pub requested: i64,

    pub status: QuotaStatus,

    /// Canonical display unit for the dimension's values (millicores / MiB / GiB).
    pub unit: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CapacityUsageItemResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: i64,
        dimension: QuotaCapacityDimension,
        limit: i64,
        percentage: f64,
        requested: i64,
        status: QuotaStatus,
        unit: impl Into<String>,
    ) -> Self {
        Self {
            current,
            dimension,
            limit,
            percentage,
            requested,
            status,
            unit: unit.into(),
            extra: serde_json::Map::new(),
        }
    }
}
