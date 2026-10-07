// this file is @generated
use serde::{Deserialize, Serialize};

/// Per-widget result of a dashboard health check (issue #2961).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WidgetHealth {
    /// The Trino validation error when `ok` is false.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub error: Option<String>,

    pub ok: bool,

    pub title: String,

    pub widget_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidgetHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool, title: impl Into<String>, widget_id: uuid::Uuid) -> Self {
        Self {
            error: None,
            ok,
            title: title.into(),
            widget_id,
            extra: serde_json::Map::new(),
        }
    }
}
