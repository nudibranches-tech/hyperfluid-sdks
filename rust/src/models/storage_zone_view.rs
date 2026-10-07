// this file is @generated
use serde::{Deserialize, Serialize};

/// A `cephZones` catalog entry joined with whether the org has enabled it.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct StorageZoneView {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub description: Option<String>,

    /// Whether an OrgStorage exists for this org in this zone.
    pub enabled: bool,

    /// External S3 endpoint of the zone's OrgStorage, once provisioned.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub external_endpoint: Option<String>,

    pub name: String,

    /// The primary zone every org has; always enabled and never removable.
    pub primary: bool,

    /// Whether the zone's OrgStorage is Ready (only meaningful when enabled).
    pub ready: bool,

    /// Whether this zone runs an S3 gateway (`spec.s3Gateway.enabled`, else the
    /// cluster default). The console uses it to hide gateway affordances rather
    /// than offer one that can only 409.
    pub s3_gateway_enabled: bool,

    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageZoneView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        name: impl Into<String>,
        primary: bool,
        ready: bool,
        s3_gateway_enabled: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            description: None,
            enabled,
            external_endpoint: None,
            name: name.into(),
            primary,
            ready,
            s3_gateway_enabled,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
