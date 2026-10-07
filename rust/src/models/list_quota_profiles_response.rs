// this file is @generated
use serde::{Deserialize, Serialize};

use super::quota_profile_response::QuotaProfileResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListQuotaProfilesResponse {
    pub profiles: Vec<QuotaProfileResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListQuotaProfilesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(profiles: Vec<QuotaProfileResponse>) -> Self {
        Self {
            profiles,
            extra: serde_json::Map::new(),
        }
    }
}
