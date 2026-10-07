// this file is @generated
use serde::{Deserialize, Serialize};

/// Position and size on the dashboard's 12-column grid.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct WidgetLayout {
    pub h: i32,

    pub w: i32,

    pub x: i32,

    pub y: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidgetLayout {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(h: i32, w: i32, x: i32, y: i32) -> Self {
        Self {
            h,
            w,
            x,
            y,
            extra: serde_json::Map::new(),
        }
    }
}
