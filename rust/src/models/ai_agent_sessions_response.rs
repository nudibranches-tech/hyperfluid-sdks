// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_agent_session_summary::AiAgentSessionSummary;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AiAgentSessionsResponse {
    pub sessions: Vec<AiAgentSessionSummary>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentSessionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sessions: Vec<AiAgentSessionSummary>) -> Self {
        Self {
            sessions,
            extra: serde_json::Map::new(),
        }
    }
}
