// this file is @generated
use serde::{Deserialize, Serialize};

/// An OS/architecture pair. Shared with the registry read views
/// ([`TagResponse`](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)`::platforms`)
/// — a single `Platform` DTO rather than a second one per consumer.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct Platform {
    pub arch: String,

    pub os: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Platform {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(arch: impl Into<String>, os: impl Into<String>) -> Self {
        Self {
            arch: arch.into(),
            os: os.into(),
            extra: serde_json::Map::new(),
        }
    }
}
