// this file is @generated
use serde::{Deserialize, Serialize};

/// The DNS record value tenants point custom domains at.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CustomDomainTargetResponse {
    /// Always `"A"`.
    pub record_type: String,

    /// IPv4 address of the cluster ingress.
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainTargetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(record_type: impl Into<String>, value: impl Into<String>) -> Self {
        Self {
            record_type: record_type.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
