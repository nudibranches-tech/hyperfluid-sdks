// this file is @generated
use serde::{Deserialize, Serialize};

use super::security_decision_log_response::SecurityDecisionLogResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ListSecurityDecisionsResponse {
    pub logs: Vec<SecurityDecisionLogResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListSecurityDecisionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(logs: Vec<SecurityDecisionLogResponse>) -> Self {
        Self {
            logs,
            extra: serde_json::Map::new(),
        }
    }
}
