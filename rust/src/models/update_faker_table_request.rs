// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_table_fields::FakerTableFields;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct UpdateFakerTableRequest {
    pub fields: Vec<FakerTableFields>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateFakerTableRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<FakerTableFields>) -> Self {
        Self {
            fields,
            extra: serde_json::Map::new(),
        }
    }
}
