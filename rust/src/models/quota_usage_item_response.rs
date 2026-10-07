// this file is @generated
use serde::{Deserialize, Serialize};

use super::{quota_resource_type::QuotaResourceType, quota_status::QuotaStatus};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct QuotaUsageItemResponse {
    pub current: i64,

    pub limit: i64,

    /// Usage percentage (0-100+), -1 if unlimited
    pub percentage: f64,

    pub resource_type: QuotaResourceType,

    pub status: QuotaStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaUsageItemResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: i64,
        limit: i64,
        percentage: f64,
        resource_type: QuotaResourceType,
        status: QuotaStatus,
    ) -> Self {
        Self {
            current,
            limit,
            percentage,
            resource_type,
            status,
            extra: serde_json::Map::new(),
        }
    }
}
