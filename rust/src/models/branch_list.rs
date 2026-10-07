// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct BranchList {
    /// All local branches, current included.
    pub branches: Vec<String>,

    /// The currently checked-out branch.
    pub current: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BranchList {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(branches: Vec<String>, current: impl Into<String>) -> Self {
        Self {
            branches,
            current: current.into(),
            extra: serde_json::Map::new(),
        }
    }
}
