// this file is @generated
use serde::{Deserialize, Serialize};

/// Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
/// absent (or null) axis CLEARS that ceiling, because clearing one is exactly
/// the operation an admin performs to loosen a limit and a merge patch would
/// read it as "leave it alone" (the same rule ADR-0039 applies to policies).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct SetApiKeyRateLimitsRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_rpm: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub max_llm_tpm: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetApiKeyRateLimitsRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            max_llm_rpm: None,
            max_llm_tpm: None,
            extra: serde_json::Map::new(),
        }
    }
}
