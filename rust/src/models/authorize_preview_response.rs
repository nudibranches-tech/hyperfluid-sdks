// this file is @generated
use serde::{Deserialize, Serialize};

/// What the caller must do next to hold a usable preview capability.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct AuthorizePreviewResponse {
    /// `null` when previews live one label under the console host: the response
    /// already carries the capability cookie, scoped to the console host, and
    /// the browser sends it to the preview subdomain on its own.
    ///
    /// Non-null when the platform pins previews to a parent of their own. The
    /// console origin cannot then set a cookie the preview host would receive,
    /// so the capability is handed over instead: load this URL once (a
    /// `fetch` is enough — nothing needs to be read from the response) and the
    /// preview host answers with a **host-only** cookie. It is
    /// protocol-relative (`//host/path`), because the console cannot see the
    /// browser-facing scheme through the proxy chain; resolve it against the
    /// document.
    ///
    /// Short-lived by design — spend it immediately.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub handoff_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthorizePreviewResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            handoff_url: None,
            extra: serde_json::Map::new(),
        }
    }
}
