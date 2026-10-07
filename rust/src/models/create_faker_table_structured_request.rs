// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_table_fields::FakerTableFields;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateFakerTableStructuredRequest {
    pub fields: Vec<FakerTableFields>,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateFakerTableStructuredRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fields: Vec<FakerTableFields>, table_name: impl Into<String>) -> Self {
        Self {
            fields,
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
