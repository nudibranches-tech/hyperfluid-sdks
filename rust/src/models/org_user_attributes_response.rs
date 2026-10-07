// this file is @generated
use serde::{Deserialize, Serialize};

use super::user_attributes_entry::UserAttributesEntry;

/// Response for organization-wide user attributes (grouped by user).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgUserAttributesResponse {
    /// Map of user_id to their attributes.
    pub users: Vec<UserAttributesEntry>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgUserAttributesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(users: Vec<UserAttributesEntry>) -> Self {
        Self {
            users,
            extra: serde_json::Map::new(),
        }
    }
}
