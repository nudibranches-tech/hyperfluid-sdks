// this file is @generated
use serde::{Deserialize, Serialize};

/// One point of the consumption-over-time series, for a single principal.
///
/// Bucket geometry matches [`ModelUsageTimePoint`]. The principal fields carry
/// the same identity and name-resolution semantics as [`PrincipalUsage`]:
/// `name` is `None` for the unknown sentinel or a since-deleted principal, and
/// `key_prefix` is populated for API keys only.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PrincipalUsageTimePoint {
    pub input_tokens: i64,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub key_prefix: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,

    pub output_tokens: i64,

    pub principal_id: String,

    pub principal_type: String,

    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrincipalUsageTimePoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        output_tokens: i64,
        principal_id: impl Into<String>,
        principal_type: impl Into<String>,
        ts: i64,
    ) -> Self {
        Self {
            input_tokens,
            key_prefix: None,
            name: None,
            output_tokens,
            principal_id: principal_id.into(),
            principal_type: principal_type.into(),
            ts,
            extra: serde_json::Map::new(),
        }
    }
}
