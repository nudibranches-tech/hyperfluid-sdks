// this file is @generated
use super::condition_view::ConditionView;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgStorageView {
    pub bucket_index_max_shards: i32,

    /// Full set of `.status.conditions` from the OrgStorage CRD, surfaced
    /// to the UI so operators can see per-subsystem state
    /// (CephObjectStore, OPA, organization, STS role).
    pub conditions: Option<Vec<ConditionView>>,

    pub default_per_bucket_quota_gb: i32,

    pub freeze_writes: bool,

    pub name: String,

    pub namespace: String,

    pub opa_endpoint: Option<String>,

    pub organization_id: Option<uuid::Uuid>,

    pub ready: bool,

    pub replication_size: i32,

    pub rgw_instances: i32,

    /// External HTTPS endpoint of the per-org s0 gateway — the org's only
    /// path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
    /// until the operator's first reconcile publishes it. Replaces the RGW
    /// endpoint this field used to carry (`hfctl storage get`'s data source;
    /// decommission PR 5e).
    pub s3_gateway_endpoint: Option<String>,

    pub storage_namespace: Option<String>,

    pub storage_quota_gb: i32,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for OrgStorageView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_index_max_shards")?;
        let field_1 = fields.optional("conditions")?;
        let field_2 = fields.required("default_per_bucket_quota_gb")?;
        let field_3 = fields.required("freeze_writes")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("namespace")?;
        let field_6 = fields.optional("opa_endpoint")?;
        let field_7 = fields.optional("organization_id")?;
        let field_8 = fields.required("ready")?;
        let field_9 = fields.required("replication_size")?;
        let field_10 = fields.required("rgw_instances")?;
        let field_11 = fields.optional("s3_gateway_endpoint")?;
        let field_12 = fields.optional("storage_namespace")?;
        let field_13 = fields.required("storage_quota_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_index_max_shards: field_0,
            conditions: field_1,
            default_per_bucket_quota_gb: field_2,
            freeze_writes: field_3,
            name: field_4,
            namespace: field_5,
            opa_endpoint: field_6,
            organization_id: field_7,
            ready: field_8,
            replication_size: field_9,
            rgw_instances: field_10,
            s3_gateway_endpoint: field_11,
            storage_namespace: field_12,
            storage_quota_gb: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgStorageView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_index_max_shards", &self.bucket_index_max_shards)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put(
            "default_per_bucket_quota_gb",
            &self.default_per_bucket_quota_gb,
        )?;
        out.put("freeze_writes", &self.freeze_writes)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "opa_endpoint", &self.opa_endpoint)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        out.put("ready", &self.ready)?;
        out.put("replication_size", &self.replication_size)?;
        out.put("rgw_instances", &self.rgw_instances)?;
        crate::models::codec::put_some(out, "s3_gateway_endpoint", &self.s3_gateway_endpoint)?;
        crate::models::codec::put_some(out, "storage_namespace", &self.storage_namespace)?;
        out.put("storage_quota_gb", &self.storage_quota_gb)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgStorageView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgStorageView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
