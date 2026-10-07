// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateApiKeyRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expires_in_days: Option<i32>,

    /// Optional per-key inference rate ceilings (ADR-0040) — how much of the
    /// organization's own rate this key may use. Absent = no key-level ceiling;
    /// the org's ceiling and the platform policy still apply.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_rpm: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_tpm: Option<i64>,

    pub name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scopes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateApiKeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            expires_in_days: None,
            max_llm_rpm: None,
            max_llm_tpm: None,
            name: name.into(),
            scopes: None,
            extra: serde_json::Map::new(),
        }
    }
}
