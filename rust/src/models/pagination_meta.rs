// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PaginationMeta {
    pub current_page: i32,

    pub first_page: i32,

    pub first_page_url: String,

    pub last_page: i32,

    pub last_page_url: String,

    pub next_page: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub next_page_url: Option<String>,

    pub per_page: i32,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub previous_page_url: Option<String>,

    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PaginationMeta {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current_page: i32,
        first_page: i32,
        first_page_url: impl Into<String>,
        last_page: i32,
        last_page_url: impl Into<String>,
        next_page: i32,
        per_page: i32,
        total: i32,
    ) -> Self {
        Self {
            current_page,
            first_page,
            first_page_url: first_page_url.into(),
            last_page,
            last_page_url: last_page_url.into(),
            next_page,
            next_page_url: None,
            per_page,
            previous_page_url: None,
            total,
            extra: serde_json::Map::new(),
        }
    }
}
