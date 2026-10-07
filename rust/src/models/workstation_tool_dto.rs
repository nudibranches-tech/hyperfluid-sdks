// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct WorkstationToolDto {
    /// Package manager: `apt`, `pip`, `pipx`, `npm`, `cargo`.
    pub manager: String,

    /// Package name as recognised by the package manager.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationToolDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(manager: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            manager: manager.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
