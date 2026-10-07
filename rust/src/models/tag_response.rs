// this file is @generated
use serde::{Deserialize, Serialize};

use super::{platform::Platform, scan_summary::ScanSummary};

/// One tag with its manifest digest, best-effort size, and platforms.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TagResponse {
    /// The manifest content digest (`Docker-Content-Digest`). Empty if the
    /// registry did not return one.
    pub digest: String,

    /// When the image was **built** — the `created` field of its config blob.
    ///
    /// Deliberately not called a push time: distribution's v2 API exposes no push
    /// timestamp at all (the tag list returns bare strings and a manifest read
    /// carries no `Last-Modified`), so this builder-stamped instant is the only
    /// time available without persisting registry notification events. For a
    /// CI-built image it tracks the push closely; a retagged or reproducibly
    /// built image can report something much older.
    ///
    /// `None` when the config blob could not be read (best-effort), when the
    /// builder omitted `created`, or when it stamped a zero/epoch sentinel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub image_created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The `os`/`architecture` platforms this tag resolves to (Docker-Hub
    /// style). For a multi-arch tag this lists every platform in the index; for
    /// a single-arch tag it is the one platform read off the config blob, or
    /// empty if that best-effort lookup failed. Never fails the tag listing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub platforms: Option<Vec<Platform>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub scan: Option<ScanSummary>,

    /// Best-effort stored size of the tag in bytes (`config.size + Σ layers[].size`).
    /// For a multi-arch index/manifest-list this is the **sum across platforms**,
    /// deduped by blob digest so a shared layer counts once, with buildx
    /// attestation manifests excluded. A child-manifest fetch failure degrades
    /// that child to `0` — hence best-effort, and marked approximate in the usage
    /// view's `byte_usage_pending`.
    pub size_bytes: i64,

    pub tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(digest: impl Into<String>, size_bytes: i64, tag: impl Into<String>) -> Self {
        Self {
            digest: digest.into(),
            image_created_at: None,
            platforms: None,
            scan: None,
            size_bytes,
            tag: tag.into(),
            extra: serde_json::Map::new(),
        }
    }
}
