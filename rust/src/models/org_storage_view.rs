// this file is @generated
use super::storage_check::StorageCheck;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgStorageView {
    /// The parts of the storage and whether each works; `ready` with a failing
    /// check is degraded storage.
    pub checks: Option<Vec<StorageCheck>>,

    pub default_per_bucket_quota_gb: i32,

    pub freeze_writes: bool,

    pub name: String,

    pub namespace: String,

    pub organization_id: Option<uuid::Uuid>,

    pub ready: bool,

    pub rgw_instances: i32,

    /// External HTTPS endpoint of the per-org s0 gateway — the org's only
    /// path to object storage (ADR-0048 Amendment 1: s0 is mandatory). `None`
    /// until the operator's first reconcile publishes it. Replaces the RGW
    /// endpoint this field used to carry (`hfctl storage get`'s data source;
    /// decommission PR 5e).
    pub s3_gateway_endpoint: Option<String>,

    pub storage_quota_gb: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgStorageView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_per_bucket_quota_gb: i32,
        freeze_writes: bool,
        name: impl Into<String>,
        namespace: impl Into<String>,
        ready: bool,
        rgw_instances: i32,
        storage_quota_gb: i32,
    ) -> Self {
        Self {
            checks: None,
            default_per_bucket_quota_gb,
            freeze_writes,
            name: name.into(),
            namespace: namespace.into(),
            organization_id: None,
            ready,
            rgw_instances,
            s3_gateway_endpoint: None,
            storage_quota_gb,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgStorageView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("checks")?;
        let field_1 = fields.required("default_per_bucket_quota_gb")?;
        let field_2 = fields.required("freeze_writes")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("namespace")?;
        let field_5 = fields.optional("organization_id")?;
        let field_6 = fields.required("ready")?;
        let field_7 = fields.required("rgw_instances")?;
        let field_8 = fields.optional("s3_gateway_endpoint")?;
        let field_9 = fields.required("storage_quota_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            checks: field_0,
            default_per_bucket_quota_gb: field_1,
            freeze_writes: field_2,
            name: field_3,
            namespace: field_4,
            organization_id: field_5,
            ready: field_6,
            rgw_instances: field_7,
            s3_gateway_endpoint: field_8,
            storage_quota_gb: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgStorageView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "checks", &self.checks)?;
        out.put(
            "default_per_bucket_quota_gb",
            &self.default_per_bucket_quota_gb,
        )?;
        out.put("freeze_writes", &self.freeze_writes)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        out.put("ready", &self.ready)?;
        out.put("rgw_instances", &self.rgw_instances)?;
        crate::models::codec::put_some(out, "s3_gateway_endpoint", &self.s3_gateway_endpoint)?;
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
