// this file is @generated
use super::{
    bucket_tag_input::BucketTagInput, lifecycle_rule_input::LifecycleRuleInput,
    object_lock_input::ObjectLockInput,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateHfBucketRequest {
    /// Lifecycle rules. Omitted or empty writes nothing. Needs
    /// `bucket:update`, plus `bucket:protection_update` for a rule that
    /// deletes previous versions or expires anything on a locked bucket.
    pub lifecycle: Option<Option<Vec<LifecycleRuleInput>>>,

    /// On an `s3`-driver zone this is the suffix only: the console prepends
    /// the organization's prefix (ADR-0048 D6) before anything is created.
    pub name: String,

    pub object_lock: Option<Option<ObjectLockInput>>,

    /// Per-bucket quota in GB, at least 1. Omit it to take the organization's
    /// default per-bucket quota on the zone. A quota above the ceiling of the
    /// organization's grant on the zone's backend is refused (403), never
    /// lowered (ADR-0048 D4).
    pub quota_gb: Option<Option<i32>>,

    /// Data classification (ADR-0048 D3, decision 13). `High` is refused when
    /// the zone's resolved backend perimeter is `Outside` the customer's
    /// certified perimeter. `None` means "unset / low default".
    pub sensitivity: Option<Option<String>>,

    /// Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`.
    pub tags: Option<Option<Vec<BucketTagInput>>>,

    /// `true` turns object versioning on from the first write; omitted or
    /// `false` writes nothing. Needs `bucket:protection_update` on the
    /// bucket. Versioning cannot be removed later, only suspended.
    pub versioning: Option<Option<bool>>,

    /// Storage zone the bucket lands in; omit for the primary. A non-default
    /// value must be a zone the org has enabled.
    pub zone_id: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateHfBucketRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            lifecycle: None,
            name: name.into(),
            object_lock: None,
            quota_gb: None,
            sensitivity: None,
            tags: None,
            versioning: None,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `lifecycle`.
    #[must_use]
    pub fn lifecycle(mut self, lifecycle: impl Into<Vec<LifecycleRuleInput>>) -> Self {
        self.lifecycle = Some(Some(lifecycle.into()));
        self
    }

    /// Sends `lifecycle` as `null`, clearing it.
    #[must_use]
    pub fn clear_lifecycle(mut self) -> Self {
        self.lifecycle = Some(None);
        self
    }

    /// Sets `object_lock`.
    #[must_use]
    pub fn object_lock(mut self, object_lock: impl Into<ObjectLockInput>) -> Self {
        self.object_lock = Some(Some(object_lock.into()));
        self
    }

    /// Sends `object_lock` as `null`, clearing it.
    #[must_use]
    pub fn clear_object_lock(mut self) -> Self {
        self.object_lock = Some(None);
        self
    }

    /// Sets `quota_gb`.
    #[must_use]
    pub fn quota_gb(mut self, quota_gb: impl Into<i32>) -> Self {
        self.quota_gb = Some(Some(quota_gb.into()));
        self
    }

    /// Sends `quota_gb` as `null`, clearing it.
    #[must_use]
    pub fn clear_quota_gb(mut self) -> Self {
        self.quota_gb = Some(None);
        self
    }

    /// Sets `sensitivity`.
    #[must_use]
    pub fn sensitivity(mut self, sensitivity: impl Into<String>) -> Self {
        self.sensitivity = Some(Some(sensitivity.into()));
        self
    }

    /// Sends `sensitivity` as `null`, clearing it.
    #[must_use]
    pub fn clear_sensitivity(mut self) -> Self {
        self.sensitivity = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<BucketTagInput>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `versioning`.
    #[must_use]
    pub fn versioning(mut self, versioning: impl Into<bool>) -> Self {
        self.versioning = Some(Some(versioning.into()));
        self
    }

    /// Sends `versioning` as `null`, clearing it.
    #[must_use]
    pub fn clear_versioning(mut self) -> Self {
        self.versioning = Some(None);
        self
    }

    /// Sets `zone_id`.
    #[must_use]
    pub fn zone_id(mut self, zone_id: impl Into<String>) -> Self {
        self.zone_id = Some(Some(zone_id.into()));
        self
    }

    /// Sends `zone_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_zone_id(mut self) -> Self {
        self.zone_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateHfBucketRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("lifecycle")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("object_lock")?;
        let field_3 = fields.nullable("quota_gb")?;
        let field_4 = fields.nullable("sensitivity")?;
        let field_5 = fields.nullable("tags")?;
        let field_6 = fields.nullable("versioning")?;
        let field_7 = fields.nullable("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            lifecycle: field_0,
            name: field_1,
            object_lock: field_2,
            quota_gb: field_3,
            sensitivity: field_4,
            tags: field_5,
            versioning: field_6,
            zone_id: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateHfBucketRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "lifecycle", &self.lifecycle)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "object_lock", &self.object_lock)?;
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "versioning", &self.versioning)?;
        crate::models::codec::put_some(out, "zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateHfBucketRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateHfBucketRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
