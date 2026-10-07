// this file is @generated
use serde::{Deserialize, Serialize};

use super::{resource_denial_count::ResourceDenialCount, user_denial_count::UserDenialCount};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecuritySummaryResponse {
    pub allowed: i64,

    pub denied: i64,

    pub top_denied_resources: Vec<ResourceDenialCount>,

    pub top_denied_users: Vec<UserDenialCount>,

    pub total_attempts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecuritySummaryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowed: i64,
        denied: i64,
        top_denied_resources: Vec<ResourceDenialCount>,
        top_denied_users: Vec<UserDenialCount>,
        total_attempts: i64,
    ) -> Self {
        Self {
            allowed,
            denied,
            top_denied_resources,
            top_denied_users,
            total_attempts,
            extra: serde_json::Map::new(),
        }
    }
}
