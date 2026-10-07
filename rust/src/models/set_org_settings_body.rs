// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct SetOrgSettingsBody {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scan_interval_hours: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetOrgSettingsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scan_interval_hours: None,
            extra: serde_json::Map::new(),
        }
    }
}
