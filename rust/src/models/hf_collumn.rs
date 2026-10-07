// this file is @generated
use serde::{Deserialize, Serialize};

use super::hf_data_type::HfDataType;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct HfCollumn {
    pub data_type: HfDataType,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfCollumn {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_type: HfDataType, name: impl Into<String>) -> Self {
        Self {
            data_type,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
