// this file is @generated
use super::{platform::Platform, scan_summary::ScanSummary};

/// One tag with its manifest digest, best-effort size, and platforms.
#[derive(Clone, Debug, PartialEq)]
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
    pub image_created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The `os`/`architecture` platforms this tag resolves to (Docker-Hub
    /// style). For a multi-arch tag this lists every platform in the index; for
    /// a single-arch tag it is the one platform read off the config blob, or
    /// empty if that best-effort lookup failed. Never fails the tag listing.
    pub platforms: Option<Vec<Platform>>,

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

impl crate::models::codec::Decode for TagResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("digest")?;
        let field_1 = fields.optional("image_created_at")?;
        let field_2 = fields.optional("platforms")?;
        let field_3 = fields.optional("scan")?;
        let field_4 = fields.required("size_bytes")?;
        let field_5 = fields.required("tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            image_created_at: field_1,
            platforms: field_2,
            scan: field_3,
            size_bytes: field_4,
            tag: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("digest", &self.digest)?;
        crate::models::codec::put_some(out, "image_created_at", &self.image_created_at)?;
        crate::models::codec::put_some(out, "platforms", &self.platforms)?;
        crate::models::codec::put_some(out, "scan", &self.scan)?;
        out.put("size_bytes", &self.size_bytes)?;
        out.put("tag", &self.tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
