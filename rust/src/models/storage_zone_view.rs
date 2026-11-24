// this file is @generated
use super::{backend_driver::BackendDriver, zone_bucket_options::ZoneBucketOptions};

/// A `cephZones` catalog entry joined with whether the org has enabled it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StorageZoneView {
    pub bucket_options: Option<ZoneBucketOptions>,

    pub description: Option<String>,

    pub driver: BackendDriver,

    /// Whether an OrgStorage exists for this org in this zone.
    pub enabled: bool,

    /// The backend's own declared endpoint, present only for an `s3`-driver
    /// backend (its `spec.s3.endpoint`) — known even before the organization
    /// enables it. A `cephRgw` backend has no endpoint of its own; once
    /// enabled its per-organization endpoint is `external_endpoint`.
    pub endpoint: Option<String>,

    /// External S3 endpoint of the zone's OrgStorage, once provisioned. s0's
    /// own external endpoint (ADR-0048 Amendment 1 / decommission PR 7,
    /// decision 7, 2026-09-30: RGW no longer has one at all).
    pub external_endpoint: Option<String>,

    /// The organization's `ObjectStorageGrant` on this zone marks it
    /// `spec.primary` (ADR-0048, plan item 3.4a): the bucket-creation picker
    /// defaults to it. Distinct from [`StorageZoneView::primary`], which
    /// marks the platform's `default` zone, not an organization's choice.
    pub grant_primary: bool,

    /// Always `true`: this listing already excludes every zone the
    /// organization's grant does not cover (ADR-0048 D4). Kept explicit so a
    /// client never has to infer "granted" from list membership alone.
    pub granted: bool,

    pub name: String,

    /// The primary zone every org has; always enabled and never removable.
    pub primary: bool,

    /// Whether the zone's OrgStorage is Ready (only meaningful when enabled).
    pub ready: bool,

    /// Whether this zone runs an S3 gateway (`spec.s3Gateway.enabled`, else the
    /// cluster default). The console uses it to hide gateway affordances rather
    /// than offer one that can only 409.
    pub s3_gateway_enabled: bool,

    /// The fixed prefix every bucket's S3 name gets on this zone, present only
    /// when its driver is `s3` (ADR-0048 D6): the console always prepends it,
    /// so the create form shows it as a non-editable part of the name instead
    /// of letting the tenant type a name the backend would refuse.
    pub s3_name_prefix: Option<String>,

    /// The backend's free-form tier label (`standard`, `archive`, `nvme-hot`,
    /// ...), presentation only (ADR-0048 decision 43). Absent when the backend
    /// declares none: no default is resolved, and no tier is shown.
    pub tier: Option<String>,

    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageZoneView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        driver: impl Into<BackendDriver>,
        enabled: bool,
        grant_primary: bool,
        granted: bool,
        name: impl Into<String>,
        primary: bool,
        ready: bool,
        s3_gateway_enabled: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket_options: None,
            description: None,
            driver: driver.into(),
            enabled,
            endpoint: None,
            external_endpoint: None,
            grant_primary,
            granted,
            name: name.into(),
            primary,
            ready,
            s3_gateway_enabled,
            s3_name_prefix: None,
            tier: None,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StorageZoneView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket_options")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("driver")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.optional("endpoint")?;
        let field_5 = fields.optional("external_endpoint")?;
        let field_6 = fields.required("grant_primary")?;
        let field_7 = fields.required("granted")?;
        let field_8 = fields.required("name")?;
        let field_9 = fields.required("primary")?;
        let field_10 = fields.required("ready")?;
        let field_11 = fields.required("s3_gateway_enabled")?;
        let field_12 = fields.optional("s3_name_prefix")?;
        let field_13 = fields.optional("tier")?;
        let field_14 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_options: field_0,
            description: field_1,
            driver: field_2,
            enabled: field_3,
            endpoint: field_4,
            external_endpoint: field_5,
            grant_primary: field_6,
            granted: field_7,
            name: field_8,
            primary: field_9,
            ready: field_10,
            s3_gateway_enabled: field_11,
            s3_name_prefix: field_12,
            tier: field_13,
            zone_id: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StorageZoneView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket_options", &self.bucket_options)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("driver", &self.driver)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "external_endpoint", &self.external_endpoint)?;
        out.put("grant_primary", &self.grant_primary)?;
        out.put("granted", &self.granted)?;
        out.put("name", &self.name)?;
        out.put("primary", &self.primary)?;
        out.put("ready", &self.ready)?;
        out.put("s3_gateway_enabled", &self.s3_gateway_enabled)?;
        crate::models::codec::put_some(out, "s3_name_prefix", &self.s3_name_prefix)?;
        crate::models::codec::put_some(out, "tier", &self.tier)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StorageZoneView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StorageZoneView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
