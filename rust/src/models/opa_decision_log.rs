// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OpaDecisionLog {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bundles: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub decision_id: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub erased: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub gate: Option<std::collections::HashMap<String, serde_json::Value>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub gateway: Option<std::collections::HashMap<String, serde_json::Value>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub input: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub labels: std::collections::HashMap<String, serde_json::Value>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub masked: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub metrics: Option<std::collections::HashMap<String, serde_json::Value>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub nd_builtin_cache: Option<bool>,

    pub path: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub query: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub req_id: Option<i64>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub request_context: Option<std::collections::HashMap<String, serde_json::Value>>,

    pub requested_by: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub result: Option<std::collections::HashMap<String, serde_json::Value>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub span_id: Option<String>,

    pub timestamp: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpaDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision_id: impl Into<String>,
        labels: std::collections::HashMap<String, serde_json::Value>,
        path: impl Into<String>,
        requested_by: impl Into<String>,
        timestamp: impl Into<String>,
    ) -> Self {
        Self {
            bundles: None,
            decision_id: decision_id.into(),
            erased: None,
            gate: None,
            gateway: None,
            input: None,
            labels,
            masked: None,
            metrics: None,
            nd_builtin_cache: None,
            path: path.into(),
            query: None,
            req_id: None,
            request_context: None,
            requested_by: requested_by.into(),
            result: None,
            span_id: None,
            timestamp: timestamp.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}
