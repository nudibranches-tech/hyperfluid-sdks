// this file is @generated
use serde::{Deserialize, Serialize};

use super::backend_driver::BackendDriver;

/// A `cephZones` catalog entry joined with whether the org has enabled it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct StorageZoneView {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    pub driver: BackendDriver,

    /// Whether an OrgStorage exists for this org in this zone.
    pub enabled: bool,

    /// The backend's own declared endpoint, present only for an `s3`-driver
    /// backend (its `spec.s3.endpoint`) — known even before the organization
    /// enables it. A `cephRgw` backend has no endpoint of its own; once
    /// enabled its per-organization endpoint is `external_endpoint`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub endpoint: Option<String>,

    /// External S3 endpoint of the zone's OrgStorage, once provisioned. s0's
    /// own external endpoint (ADR-0048 Amendment 1 / decommission PR 7,
    /// decision 7, 2026-09-30: RGW no longer has one at all).
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub s3_name_prefix: Option<String>,

    /// The backend's free-form tier label (`standard`, `archive`, `nvme-hot`,
    /// ...), presentation only (ADR-0048 decision 43). Absent when the backend
    /// declares none: no default is resolved, and no tier is shown.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tier: Option<String>,

    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageZoneView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        driver: BackendDriver,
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
            description: None,
            driver,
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
