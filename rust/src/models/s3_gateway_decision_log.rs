// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct S3GatewayDecisionLog {
    pub action: String,

    pub allow: bool,

    pub backend_id: String,

    pub backend_kind: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub backend_status: Option<i64>,

    pub bucket: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub copy_source: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub decision_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub delete_keys: Option<Vec<String>>,

    pub denied_keys: Vec<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub object: Option<String>,

    pub obligations: std::collections::HashMap<String, serde_json::Value>,

    pub organization_id: uuid::Uuid,

    pub outcome: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub prefix: Option<String>,

    pub reason: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub span_id: Option<String>,

    pub subject: String,

    pub tenant: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl S3GatewayDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        allow: bool,
        backend_id: impl Into<String>,
        backend_kind: impl Into<String>,
        bucket: impl Into<String>,
        decision_id: impl Into<String>,
        denied_keys: Vec<String>,
        obligations: std::collections::HashMap<String, serde_json::Value>,
        organization_id: uuid::Uuid,
        outcome: impl Into<String>,
        reason: impl Into<String>,
        subject: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allow,
            backend_id: backend_id.into(),
            backend_kind: backend_kind.into(),
            backend_status: None,
            bucket: bucket.into(),
            copy_source: None,
            decision_id: decision_id.into(),
            delete_keys: None,
            denied_keys,
            object: None,
            obligations,
            organization_id,
            outcome: outcome.into(),
            prefix: None,
            reason: reason.into(),
            span_id: None,
            subject: subject.into(),
            tenant: tenant.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
