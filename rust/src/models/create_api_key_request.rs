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

    /// Sets `expires_in_days`.
    #[must_use]
    pub fn expires_in_days(mut self, expires_in_days: impl Into<i32>) -> Self {
        self.expires_in_days = Some(expires_in_days.into());
        self
    }

    /// Sets `max_llm_rpm`.
    #[must_use]
    pub fn max_llm_rpm(mut self, max_llm_rpm: impl Into<i32>) -> Self {
        self.max_llm_rpm = Some(max_llm_rpm.into());
        self
    }

    /// Sets `max_llm_tpm`.
    #[must_use]
    pub fn max_llm_tpm(mut self, max_llm_tpm: impl Into<i64>) -> Self {
        self.max_llm_tpm = Some(max_llm_tpm.into());
        self
    }

    /// Sets `scopes`.
    #[must_use]
    pub fn scopes(mut self, scopes: impl Into<Vec<String>>) -> Self {
        self.scopes = Some(scopes.into());
        self
    }
}
