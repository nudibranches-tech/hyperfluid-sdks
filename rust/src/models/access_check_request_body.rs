// this file is @generated
use serde::{Deserialize, Serialize};

use super::access_check_item::AccessCheckItem;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct AccessCheckRequestBody {
    pub checks: Vec<AccessCheckItem>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessCheckRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(checks: Vec<AccessCheckItem>) -> Self {
        Self {
            checks,
            extra: serde_json::Map::new(),
        }
    }
}
