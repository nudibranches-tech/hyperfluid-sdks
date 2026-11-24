// this file is @generated
use super::{
    bucket_tags_view::BucketTagsView, config_applied_view::ConfigAppliedView,
    resource_origin::ResourceOrigin,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HfBucketDetail {
    /// The bucket is under Object Lock and the platform backs up its backend
    /// (`Managed` coverage), but that copy keeps neither the retention, the
    /// legal holds nor the previous versions: a restore would not be locked
    /// as the bucket is. False for a bucket the platform does not back up.
    pub backup_lock_metadata_not_preserved: Option<bool>,

    /// Tenant-prefixed bucket name materialized by the operator on RGW
    /// (i.e. `.status.bucket_name`). Equals `name` for non-prefixed
    /// deployments; surfaced separately so the UI can show what the
    /// underlying object store actually sees. `None` while the operator
    /// has not yet stamped the status field.
    pub bucket_name: Option<String>,

    pub config_applied: ConfigAppliedView,

    pub created_at: String,

    /// True once the bucket is being deleted (the HFBucket has a
    /// `deletionTimestamp`) and the operator's finalizer has not let it go
    /// yet: whatever `ready` says, the bucket is on its way out.
    pub deleting: Option<bool>,

    /// External HTTPS S3 endpoint URL clients use to reach this bucket.
    pub endpoint: Option<String>,

    /// True when writes are administratively frozen on this bucket.
    pub freeze_writes: bool,

    pub harbor_name: String,

    pub name: String,

    /// Object count from the same reading. `None` likewise.
    pub object_count: Option<i64>,

    /// Effective per-bucket quota in GB actually enforced on RGW: an explicit
    /// `spec.quotaGb` override if set, otherwise the org-wide default. `None`
    /// means no quota is enforced (genuinely unlimited).
    pub quota_gb: Option<i32>,

    /// True when `quota_gb` reflects the org-wide default rather than an
    /// explicit per-bucket override (the bucket has no `spec.quotaGb` and
    /// inherits `OrgStorage.defaultPerBucketQuotaGb`). Lets the UI show the
    /// inherited value without pinning it as an override on save.
    pub quota_is_default: bool,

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

    pub ready: bool,

    /// The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    /// `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    pub ready_reason: Option<String>,

    /// S3-protocol region clients must sign with. This is the RGW zonegroup
    /// `api_name` the backend signs SigV4 against (`"default"`), **not** a
    /// physical location — surfaced so SDKs can be configured correctly.
    pub region: String,

    /// True when this bucket's zone runs an S3 gateway, i.e. when a session
    /// could actually be minted for it. Resolved with the SAME predicate the
    /// session endpoint enforces, so the console cannot offer a credential the
    /// server would refuse — nor hide one it would grant.
    pub s3_gateway_enabled: bool,

    /// Bytes the bucket holds on its backend, unfinished multipart uploads
    /// and noncurrent versions included, as the platform's usage sweep last
    /// read it (every 15 minutes). `None` until the bucket has a reading less
    /// than an hour old.
    pub size_bytes: Option<i64>,

    pub source: Option<ResourceOrigin>,

    pub status_message: Option<String>,

    pub tags: BucketTagsView,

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

impl HfBucketDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config_applied: ConfigAppliedView,
        created_at: impl Into<String>,
        freeze_writes: bool,
        harbor_name: impl Into<String>,
        name: impl Into<String>,
        quota_is_default: bool,
        ready: bool,
        region: impl Into<String>,
        s3_gateway_enabled: bool,
        tags: BucketTagsView,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            backup_lock_metadata_not_preserved: None,
            bucket_name: None,
            config_applied,
            created_at: created_at.into(),
            deleting: None,
            endpoint: None,
            freeze_writes,
            harbor_name: harbor_name.into(),
            name: name.into(),
            object_count: None,
            quota_gb: None,
            quota_is_default,
            read_only: None,
            read_only_reason: None,
            read_only_reason_code: None,
            ready,
            ready_reason: None,
            region: region.into(),
            s3_gateway_enabled,
            size_bytes: None,
            source: None,
            status_message: None,
            tags,
            zone_id: zone_id.into(),
            zone_name: None,
            zone_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HfBucketDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup_lock_metadata_not_preserved")?;
        let field_1 = fields.optional("bucket_name")?;
        let field_2 = fields.required("config_applied")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("deleting")?;
        let field_5 = fields.optional("endpoint")?;
        let field_6 = fields.required("freeze_writes")?;
        let field_7 = fields.required("harbor_name")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.optional("object_count")?;
        let field_10 = fields.optional("quota_gb")?;
        let field_11 = fields.required("quota_is_default")?;
        let field_12 = fields.optional("read_only")?;
        let field_13 = fields.optional("read_only_reason")?;
        let field_14 = fields.optional("read_only_reason_code")?;
        let field_15 = fields.required("ready")?;
        let field_16 = fields.optional("ready_reason")?;
        let field_17 = fields.required("region")?;
        let field_18 = fields.required("s3_gateway_enabled")?;
        let field_19 = fields.optional("size_bytes")?;
        let field_20 = fields.optional("source")?;
        let field_21 = fields.optional("status_message")?;
        let field_22 = fields.required("tags")?;
        let field_23 = fields.required("zone_id")?;
        let field_24 = fields.optional("zone_name")?;
        let field_25 = fields.optional("zone_tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_lock_metadata_not_preserved: field_0,
            bucket_name: field_1,
            config_applied: field_2,
            created_at: field_3,
            deleting: field_4,
            endpoint: field_5,
            freeze_writes: field_6,
            harbor_name: field_7,
            name: field_8,
            object_count: field_9,
            quota_gb: field_10,
            quota_is_default: field_11,
            read_only: field_12,
            read_only_reason: field_13,
            read_only_reason_code: field_14,
            ready: field_15,
            ready_reason: field_16,
            region: field_17,
            s3_gateway_enabled: field_18,
            size_bytes: field_19,
            source: field_20,
            status_message: field_21,
            tags: field_22,
            zone_id: field_23,
            zone_name: field_24,
            zone_tier: field_25,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HfBucketDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "backup_lock_metadata_not_preserved",
            &self.backup_lock_metadata_not_preserved,
        )?;
        crate::models::codec::put_some(out, "bucket_name", &self.bucket_name)?;
        out.put("config_applied", &self.config_applied)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "deleting", &self.deleting)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        out.put("freeze_writes", &self.freeze_writes)?;
        out.put("harbor_name", &self.harbor_name)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "object_count", &self.object_count)?;
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        out.put("quota_is_default", &self.quota_is_default)?;
        crate::models::codec::put_some(out, "read_only", &self.read_only)?;
        crate::models::codec::put_some(out, "read_only_reason", &self.read_only_reason)?;
        crate::models::codec::put_some(out, "read_only_reason_code", &self.read_only_reason_code)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "ready_reason", &self.ready_reason)?;
        out.put("region", &self.region)?;
        out.put("s3_gateway_enabled", &self.s3_gateway_enabled)?;
        crate::models::codec::put_some(out, "size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "source", &self.source)?;
        crate::models::codec::put_some(out, "status_message", &self.status_message)?;
        out.put("tags", &self.tags)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::put_some(out, "zone_name", &self.zone_name)?;
        crate::models::codec::put_some(out, "zone_tier", &self.zone_tier)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HfBucketDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HfBucketDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
