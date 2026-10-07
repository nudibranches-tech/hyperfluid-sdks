// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_agent_capability_response::AiAgentCapabilityResponse;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentCapabilitiesResponse {
    pub capabilities: Vec<AiAgentCapabilityResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentCapabilitiesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(capabilities: Vec<AiAgentCapabilityResponse>) -> Self {
        Self {
            capabilities,
            extra: serde_json::Map::new(),
        }
    }
}
