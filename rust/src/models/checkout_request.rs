// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CheckoutRequest {
    /// Branch to switch to (or create when `create` is true).
    pub branch: String,

    /// Create the branch from the current HEAD instead of switching to an
    /// existing one (`git checkout -b`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub create: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckoutRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(branch: impl Into<String>) -> Self {
        Self {
            branch: branch.into(),
            create: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `create`.
    #[must_use]
    pub fn create(mut self, create: impl Into<bool>) -> Self {
        self.create = Some(create.into());
        self
    }
}
