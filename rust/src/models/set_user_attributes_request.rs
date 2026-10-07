// this file is @generated
use serde::{Deserialize, Serialize};

/// Request to set all attributes for a user (replaces existing).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct SetUserAttributesRequest {
    /// List of attributes in `namespace::value` format.
    /// Example: `["region::occitanie", "department::sales"]`
    ///
    /// Repeats are collapsed, so the limit applies to distinct attributes. The
    /// namespaces `role`, `email`, `email_domain` and `client_id` are reserved —
    /// the authorization bundles derive keys of those names from the principal's
    /// own identity and roles, so an attribute using one is refused.
    pub attributes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetUserAttributesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>) -> Self {
        Self {
            attributes,
            extra: serde_json::Map::new(),
        }
    }
}
