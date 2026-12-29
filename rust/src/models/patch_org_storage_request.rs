// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchOrgStorageRequest {
    /// New default per-bucket quota in GB. Applied to *new* buckets.
    pub default_per_bucket_quota_gb: Option<Option<i32>>,

    /// Org-wide kill switch. `true` denies all mutating S3 ops across the org
    /// until flipped back. Reads stay unaffected.
    pub freeze_writes: Option<Option<bool>>,

    /// Object storage gateway replicas.
    pub rgw_instances: Option<Option<i32>>,

    /// Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit.
    pub storage_quota_gb: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchOrgStorageRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_per_bucket_quota_gb: None,
            freeze_writes: None,
            rgw_instances: None,
            storage_quota_gb: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_per_bucket_quota_gb`.
    #[must_use]
    pub fn default_per_bucket_quota_gb(
        mut self,
        default_per_bucket_quota_gb: impl Into<i32>,
    ) -> Self {
        self.default_per_bucket_quota_gb = Some(Some(default_per_bucket_quota_gb.into()));
        self
    }

    /// Sends `default_per_bucket_quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_per_bucket_quota_gb(mut self) -> Self {
        self.default_per_bucket_quota_gb = Some(None);
        self
    }

    /// Sets `freeze_writes`.
    #[must_use]
    pub fn freeze_writes(mut self, freeze_writes: impl Into<bool>) -> Self {
        self.freeze_writes = Some(Some(freeze_writes.into()));
        self
    }

    /// Sends `freeze_writes` as `null`, clearing it.
    #[must_use]
    pub fn clear_freeze_writes(mut self) -> Self {
        self.freeze_writes = Some(None);
        self
    }

    /// Sets `rgw_instances`.
    #[must_use]
    pub fn rgw_instances(mut self, rgw_instances: impl Into<i32>) -> Self {
        self.rgw_instances = Some(Some(rgw_instances.into()));
        self
    }

    /// Sends `rgw_instances` as `null`, clearing it.
    #[must_use]
    pub fn clear_rgw_instances(mut self) -> Self {
        self.rgw_instances = Some(None);
        self
    }

    /// Sets `storage_quota_gb`.
    #[must_use]
    pub fn storage_quota_gb(mut self, storage_quota_gb: impl Into<i32>) -> Self {
        self.storage_quota_gb = Some(Some(storage_quota_gb.into()));
        self
    }

    /// Sends `storage_quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage_quota_gb(mut self) -> Self {
        self.storage_quota_gb = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchOrgStorageRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("default_per_bucket_quota_gb")?;
        let field_1 = fields.nullable("freeze_writes")?;
        let field_2 = fields.nullable("rgw_instances")?;
        let field_3 = fields.nullable("storage_quota_gb")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_per_bucket_quota_gb: field_0,
            freeze_writes: field_1,
            rgw_instances: field_2,
            storage_quota_gb: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchOrgStorageRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "default_per_bucket_quota_gb",
            &self.default_per_bucket_quota_gb,
        )?;
        crate::models::codec::put_some(out, "freeze_writes", &self.freeze_writes)?;
        crate::models::codec::put_some(out, "rgw_instances", &self.rgw_instances)?;
        crate::models::codec::put_some(out, "storage_quota_gb", &self.storage_quota_gb)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchOrgStorageRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchOrgStorageRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
