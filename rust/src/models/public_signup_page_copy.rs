// this file is @generated
use serde::{Deserialize, Serialize};

/// The public read: overrides already shaped as i18next resource bundles,
/// keyed by console namespace (`signup`, `invite`, `system`) and nested exactly
/// like the shipped locale files, so the SPA merges them in without mapping
/// anything itself.
///
/// Only overridden keys appear. An empty `bundles` is the normal answer on a
/// deployment that never customised the copy.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PublicSignupPageCopy {
    /// `{ "signup": { "brand": { "tagline": "…" } } }`
    pub bundles: std::collections::HashMap<String, serde_json::Value>,

    pub locale: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PublicSignupPageCopy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bundles: std::collections::HashMap<String, serde_json::Value>,
        locale: impl Into<String>,
    ) -> Self {
        Self {
            bundles,
            locale: locale.into(),
            extra: serde_json::Map::new(),
        }
    }
}
