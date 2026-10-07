// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateDomainVerificationRequestBody {
    /// Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
    /// fully-qualified domain name; immutable after creation.
    pub apex: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateDomainVerificationRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(apex: impl Into<String>) -> Self {
        Self {
            apex: apex.into(),
            extra: serde_json::Map::new(),
        }
    }
}
