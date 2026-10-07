// this file is @generated
use serde::{Deserialize, Serialize};

use super::contextual_restriction_response::ContextualRestrictionResponse;

/// Response for list of contextual restrictions.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListContextualRestrictionsResponse {
    pub restrictions: Vec<ContextualRestrictionResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListContextualRestrictionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(restrictions: Vec<ContextualRestrictionResponse>) -> Self {
        Self {
            restrictions,
            extra: serde_json::Map::new(),
        }
    }
}
