// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct SecurityDecisionLogResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_ip: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub data_dock_id: Option<uuid::Uuid>,

    pub decision: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub decision_reason: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub evaluated_restrictions: Option<serde_json::Value>,

    pub evaluated_switches: serde_json::Value,

    pub operation: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query_hash: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub request_id: Option<uuid::Uuid>,

    pub resource_path: String,

    pub resource_type: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub user_agent: Option<String>,

    pub user_context: serde_json::Value,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecurityDecisionLogResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision: impl Into<String>,
        evaluated_switches: serde_json::Value,
        operation: impl Into<String>,
        resource_path: impl Into<String>,
        resource_type: impl Into<String>,
        user_context: serde_json::Value,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            client_ip: None,
            data_dock_id: None,
            decision: decision.into(),
            decision_reason: None,
            evaluated_restrictions: None,
            evaluated_switches,
            operation: operation.into(),
            query_hash: None,
            request_id: None,
            resource_path: resource_path.into(),
            resource_type: resource_type.into(),
            user_agent: None,
            user_context,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
