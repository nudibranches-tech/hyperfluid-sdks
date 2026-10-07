// this file is @generated
use serde::{Deserialize, Serialize};

use super::service_link_kind::ServiceLinkKind;

/// One endpoint of a link: a service of a known kind, referenced by name within
/// the harbor namespace the link lives in (both endpoints live there).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ServiceRef {
    pub kind: ServiceLinkKind,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: ServiceLinkKind, name: impl Into<String>) -> Self {
        Self {
            kind,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
