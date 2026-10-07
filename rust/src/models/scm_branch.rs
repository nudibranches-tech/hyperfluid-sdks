// this file is @generated
use serde::{Deserialize, Serialize};

/// A branch the user can pick after settling on a repo.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ScmBranch {
    pub name: String,

    pub protected: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmBranch {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, protected: bool) -> Self {
        Self {
            name: name.into(),
            protected,
            extra: serde_json::Map::new(),
        }
    }
}
