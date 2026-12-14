// this file is @generated
use super::{bucket_tags_view::BucketTagsView, resource_origin::ResourceOrigin};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfBucketView {
    /// RFC 3339 timestamp of when the HFBucket CR was created in the cluster.
    pub created_at: Option<String>,

    /// True once the bucket is being deleted (the HFBucket has a
    /// `deletionTimestamp`) and the operator's finalizer has not let it go
    /// yet: whatever `ready` says, the bucket is on its way out.
    pub deleting: Option<bool>,

    pub harbor_name: String,

    pub name: String,

    pub namespace: String,

    /// True when the bucket's grant on its backend is gone (ADR-0048 D4, the
    /// HFBucket's `GrantRevoked` condition): the bucket is kept and readable,
    /// but writes are refused and nothing new is created on it.
    pub read_only: Option<bool>,

    /// Why the bucket is read-only: the `GrantRevoked` condition's message,
    /// in the operator's words (it names CRD fields). Secondary detail: a
    /// tenant-facing UI words `read_only_reason_code` instead.
    pub read_only_reason: Option<String>,

    /// The `GrantRevoked` condition's reason, a stable code for why the
    /// bucket is read-only: `NoGrant`, `HarborNotGranted`, `DuplicateGrant`,
    /// `BackendNotFound`, `PlatformBackend`, `SharedIsolationNotAccepted`
    /// (the operator's `GrantRefusal` reasons), or `GrantRevoked` when it
    /// gave none.
    pub read_only_reason_code: Option<String>,

    /// True when the operator has marked the bucket as Ready in `.status`.
    pub ready: bool,

    /// The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    /// `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    pub ready_reason: Option<String>,

    pub source: Option<ResourceOrigin>,

    pub status_message: Option<String>,

    pub tags: Option<BucketTagsView>,

    /// Storage zone the bucket lives in (`"default"` for the primary).
    pub zone_id: String,

    /// The zone's display name, from the backend catalogue — present even
    /// while the zone is not granted (and so absent from the zone list).
    /// `None` when no backend serves the zone any more.
    pub zone_name: Option<String>,

    /// The zone backend's free-form tier label (`spec.tier`), from the same
    /// catalogue; `None` when it has none or no backend serves the zone.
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
            read_only: None,
            read_only_reason: None,
            read_only_reason_code: None,
            ready,
            ready_reason: None,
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
        let field_5 = fields.optional("read_only")?;
        let field_6 = fields.optional("read_only_reason")?;
        let field_7 = fields.optional("read_only_reason_code")?;
        let field_8 = fields.required("ready")?;
        let field_9 = fields.optional("ready_reason")?;
        let field_10 = fields.optional("source")?;
        let field_11 = fields.optional("status_message")?;
        let field_12 = fields.optional("tags")?;
        let field_13 = fields.required("zone_id")?;
        let field_14 = fields.optional("zone_name")?;
        let field_15 = fields.optional("zone_tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            deleting: field_1,
            harbor_name: field_2,
            name: field_3,
            namespace: field_4,
            read_only: field_5,
            read_only_reason: field_6,
            read_only_reason_code: field_7,
            ready: field_8,
            ready_reason: field_9,
            source: field_10,
            status_message: field_11,
            tags: field_12,
            zone_id: field_13,
            zone_name: field_14,
            zone_tier: field_15,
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
        crate::models::codec::put_some(out, "read_only", &self.read_only)?;
        crate::models::codec::put_some(out, "read_only_reason", &self.read_only_reason)?;
        crate::models::codec::put_some(out, "read_only_reason_code", &self.read_only_reason_code)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "ready_reason", &self.ready_reason)?;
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
