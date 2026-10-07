// this file is @generated
use serde::{Deserialize, Serialize};

use super::faker_schema_overview::FakerSchemaOverview;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GetFakerSchemaResponse {
    pub data: Vec<FakerSchemaOverview>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetFakerSchemaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<FakerSchemaOverview>) -> Self {
        Self {
            data,
            extra: serde_json::Map::new(),
        }
    }
}
