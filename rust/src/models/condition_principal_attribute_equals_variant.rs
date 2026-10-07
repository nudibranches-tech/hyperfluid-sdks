// this file is @generated
use serde::{Deserialize, Serialize};

/// Applies only if the principal carries attribute `key` with `value` among
/// its values. Sourced from the identity: curated claims (`email`,
/// `email_domain`, `client_id`) and the user's per-org RLS attributes
/// (`namespace::value`, grouped by namespace — e.g. `region == "occitanie"`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ConditionPrincipalAttributeEqualsVariant {
    pub key: String,

    pub kind: String,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConditionPrincipalAttributeEqualsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, value: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            kind: "principal_attribute_equals".into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}
