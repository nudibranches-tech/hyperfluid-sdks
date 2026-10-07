// this file is @generated
use serde::{Deserialize, Serialize};

use super::{faker_field_type::FakerFieldType, faker_table_template::FakerTableTemplate};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct GetFakerFieldTypesResponse {
    pub data: Vec<FakerFieldType>,

    pub templates: Vec<FakerTableTemplate>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GetFakerFieldTypesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: Vec<FakerFieldType>, templates: Vec<FakerTableTemplate>) -> Self {
        Self {
            data,
            templates,
            extra: serde_json::Map::new(),
        }
    }
}
