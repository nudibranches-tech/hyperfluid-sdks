// this file is @generated
use serde::{Deserialize, Serialize};

use super::condition_view::ConditionView;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrgStorageView {
    pub bucket_index_max_shards: i32,

    /// Full set of `.status.conditions` from the OrgStorage CRD, surfaced
    /// to the UI so operators can see per-subsystem state
    /// (CephObjectStore, OPA, organization, STS role).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub conditions: Option<Vec<ConditionView>>,

    pub default_per_bucket_quota_gb: i32,

    pub freeze_writes: bool,

    pub name: String,

    pub namespace: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub opa_endpoint: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub organization_id: Option<uuid::Uuid>,

    pub ready: bool,

    pub replication_size: i32,

    pub rgw_instances: i32,

    /// External HTTPS endpoint of the per-org s0 gateway — the org's only
    /// path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
    /// until the operator's first reconcile publishes it. Replaces the RGW
    /// endpoint this field used to carry (`hfctl storage get`'s data source;
    /// decommission PR 5e).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub s3_gateway_endpoint: Option<String>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub storage_namespace: Option<String>,

    pub storage_quota_gb: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgStorageView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_index_max_shards: i32,
        default_per_bucket_quota_gb: i32,
        freeze_writes: bool,
        name: impl Into<String>,
        namespace: impl Into<String>,
        ready: bool,
        replication_size: i32,
        rgw_instances: i32,
        storage_quota_gb: i32,
    ) -> Self {
        Self {
            bucket_index_max_shards,
            conditions: None,
            default_per_bucket_quota_gb,
            freeze_writes,
            name: name.into(),
            namespace: namespace.into(),
            opa_endpoint: None,
            organization_id: None,
            ready,
            replication_size,
            rgw_instances,
            s3_gateway_endpoint: None,
            storage_namespace: None,
            storage_quota_gb,
            extra: serde_json::Map::new(),
        }
    }
}
