// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_table_overview::FakerTableOverview;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GetFakerTablesResponse {
    pub data: Vec<FakerTableOverview>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetFakerTablesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<FakerTableOverview>) -> Self {
        Self {
            data,
            extra: serde_json::Map::new(),
        }
    }
}
