// this file is @generated
use serde::{Deserialize, Serialize};

use super::test_image_pull_failure::TestImagePullFailure;

/// Result of an interactive image-pull credential test.
///
/// The endpoint always returns `200 OK` on a completed test — `ok` discriminates
/// between a successful manifest probe and a structured registry-side failure.
/// Surfacing failures as part of a single response shape (rather than a 4xx with
/// a different body) keeps the generated OpenAPI client typed and lets the UI
/// branch on `reason` without piggy-backing on HTTP status codes.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TestImagePullResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub failure: Option<TestImagePullFailure>,

    /// `true` when the registry returned a manifest, `false` for any
    /// structured pull failure (auth, not found, tag not found, network, …).
    pub ok: bool,

    /// Manifest digest reported by the registry, e.g. `sha256:…`. Present when
    /// `ok` is `true`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolved_digest: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ok: bool) -> Self {
        Self {
            failure: None,
            ok,
            resolved_digest: None,
            extra: serde_json::Map::new(),
        }
    }
}
