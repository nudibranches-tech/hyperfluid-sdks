// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    capacity_usage_item_response::CapacityUsageItemResponse,
    quota_profile_response::QuotaProfileResponse,
    quota_usage_item_response::QuotaUsageItemResponse,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrganizationQuotaResponse {
    pub capacity: Vec<CapacityUsageItemResponse>,

    pub profile: QuotaProfileResponse,

    pub usage: Vec<QuotaUsageItemResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationQuotaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capacity: Vec<CapacityUsageItemResponse>,
        profile: QuotaProfileResponse,
        usage: Vec<QuotaUsageItemResponse>,
    ) -> Self {
        Self {
            capacity,
            profile,
            usage,
            extra: serde_json::Map::new(),
        }
    }
}
