// this file is @generated
use super::{bucket_tags_view::BucketTagsView, resource_origin::ResourceOrigin};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfBucketView {
    /// RFC 3339 timestamp of when the bucket was created.
    pub created_at: Option<String>,

    /// True once the bucket is being deleted and is not gone yet: whatever `ready` says, the bucket
    /// is on its way out.
    pub deleting: Option<bool>,

    pub harbor_name: String,

    pub name: String,

    pub namespace: String,

    /// Object count from the same reading. Absent likewise.
    pub object_count: Option<i64>,

    /// The quota applied to the bucket, in GB: its own, otherwise its storage
    /// zone's default, capped by the organization's grant on that zone. Absent
    /// when there is none, or when the zone's default could not be read.
    pub quota_gb: Option<i32>,

    /// True when the bucket's grant on its backend is gone: the bucket is kept and readable,
    /// but writes are refused and nothing new is created on it.
    pub read_only: Option<bool>,

    /// Why the bucket is read-only, in the platform's words. For a message shown to users, use
    /// `read_only_reason_code` instead.
    pub read_only_reason: Option<String>,

    /// The `GrantRevoked` condition's reason, a stable code for why the
    /// bucket is read-only: `NoGrant`, `HarborNotGranted`, `DuplicateGrant`,
    /// `BackendNotFound`, `PlatformBackend`, `SharedIsolationNotAccepted`
    /// (the platform's `GrantRefusal` reasons), or `GrantRevoked` when it
    /// gave none.
    pub read_only_reason_code: Option<String>,

    /// True when the platform has marked the bucket as Ready in `.status`.
    pub ready: bool,

    /// The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    /// `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    pub ready_reason: Option<String>,

    /// Bytes the bucket holds on its backend, unfinished multipart uploads
    /// and noncurrent versions included, as the platform's usage sweep last
    /// read it (every 15 minutes). Absent until the bucket has a reading less
    /// than an hour old.
    pub size_bytes: Option<i64>,

    pub source: Option<ResourceOrigin>,

    pub status_message: Option<String>,

    pub tags: Option<BucketTagsView>,

    /// Storage zone the bucket lives in (`"default"` for the primary).
    pub zone_id: String,

    /// The zone's display name, from the backend catalogue — present even
    /// while the zone is not granted (and so absent from the zone list).
    /// Absent when no backend serves the zone any more.
    pub zone_name: Option<String>,

    /// The zone backend's free-form tier label (`spec.tier`), from the same
    /// catalogue; absent when it has none or no backend serves the zone.
    pub zone_tier: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HfBucketView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_name: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        ready: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            created_at: None,
            deleting: None,
            harbor_name: harbor_name.into(),
            name: name.into(),
            namespace: namespace.into(),
            object_count: None,
            quota_gb: None,
            read_only: None,
            read_only_reason: None,
            read_only_reason_code: None,
            ready,
            ready_reason: None,
            size_bytes: None,
            source: None,
            status_message: None,
            tags: None,
            zone_id: zone_id.into(),
            zone_name: None,
            zone_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfBucketView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.optional("deleting")?;
        let field_2 = fields.required("harbor_name")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("namespace")?;
        let field_5 = fields.optional("object_count")?;
        let field_6 = fields.optional("quota_gb")?;
        let field_7 = fields.optional("read_only")?;
        let field_8 = fields.optional("read_only_reason")?;
        let field_9 = fields.optional("read_only_reason_code")?;
        let field_10 = fields.required("ready")?;
        let field_11 = fields.optional("ready_reason")?;
        let field_12 = fields.optional("size_bytes")?;
        let field_13 = fields.optional("source")?;
        let field_14 = fields.optional("status_message")?;
        let field_15 = fields.optional("tags")?;
        let field_16 = fields.required("zone_id")?;
        let field_17 = fields.optional("zone_name")?;
        let field_18 = fields.optional("zone_tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            deleting: field_1,
            harbor_name: field_2,
            name: field_3,
            namespace: field_4,
            object_count: field_5,
            quota_gb: field_6,
            read_only: field_7,
            read_only_reason: field_8,
            read_only_reason_code: field_9,
            ready: field_10,
            ready_reason: field_11,
            size_bytes: field_12,
            source: field_13,
            status_message: field_14,
            tags: field_15,
            zone_id: field_16,
            zone_name: field_17,
            zone_tier: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfBucketView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deleting", &self.deleting)?;
        out.put("harbor_name", &self.harbor_name)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "object_count", &self.object_count)?;
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        crate::models::codec::put_some(out, "read_only", &self.read_only)?;
        crate::models::codec::put_some(out, "read_only_reason", &self.read_only_reason)?;
        crate::models::codec::put_some(out, "read_only_reason_code", &self.read_only_reason_code)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "ready_reason", &self.ready_reason)?;
        crate::models::codec::put_some(out, "size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        crate::models::codec::put_some(out, "status_message", &self.status_message)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::put_some(out, "zone_name", &self.zone_name)?;
        crate::models::codec::put_some(out, "zone_tier", &self.zone_tier)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfBucketView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfBucketView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
