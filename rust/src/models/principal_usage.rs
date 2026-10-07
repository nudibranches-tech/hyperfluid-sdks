// this file is @generated
use serde::{Deserialize, Serialize};

/// Token totals grouped by principal. `principal_type` is `"api_key"` |
/// `"service_account"` | `"user"` | `"unknown"`; `principal_id` is the
/// principal's console DB row id (or `"unknown"`). `name` is `None` for the
/// unknown sentinel or a principal that has since been deleted; `key_prefix` is
/// populated for API-key principals only.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrincipalUsage {
    pub input_tokens: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub key_prefix: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    pub output_tokens: i64,

    pub principal_id: String,

    pub principal_type: String,

    pub request_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrincipalUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        output_tokens: i64,
        principal_id: impl Into<String>,
        principal_type: impl Into<String>,
        request_count: i64,
    ) -> Self {
        Self {
            input_tokens,
            key_prefix: None,
            name: None,
            output_tokens,
            principal_id: principal_id.into(),
            principal_type: principal_type.into(),
            request_count,
            extra: serde_json::Map::new(),
        }
    }
}
