// this file is @generated

/// Audit payload of a bucket creation: who created it, where, and with what.
/// Tag keys are recorded, never their values.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketCreatedLog {
    /// `user:<user id>` or `sa:<client id>`.
    pub actor: String,

    pub bucket: String,

    pub harbor: String,

    pub lifecycle_rule_ids: Option<Vec<String>>,

    pub object_lock: bool,

    /// `GOVERNANCE` or `COMPLIANCE`, when a default retention was set.
    pub object_lock_mode: Option<String>,

    pub object_lock_retention_days: Option<i32>,

    pub object_lock_retention_years: Option<i32>,

    /// `console` (the console and its API) or `s3` (the S3 endpoint).
    pub origin: String,

    pub quota_gb: Option<i32>,

    /// What every grant on the bucket names: `<environment slug>/<object
    /// name>`; named `resource_id` so the audit-log API's filter reaches it.
    pub resource_id: String,

    pub sensitivity: Option<String>,

    pub tag_keys: Option<Vec<String>>,

    pub versioning_enabled: bool,

    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketCreatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        bucket: impl Into<String>,
        harbor: impl Into<String>,
        object_lock: bool,
        origin: impl Into<String>,
        resource_id: impl Into<String>,
        versioning_enabled: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            actor: actor.into(),
            bucket: bucket.into(),
            harbor: harbor.into(),
            lifecycle_rule_ids: None,
            object_lock,
            object_lock_mode: None,
            object_lock_retention_days: None,
            object_lock_retention_years: None,
            origin: origin.into(),
            quota_gb: None,
            resource_id: resource_id.into(),
            sensitivity: None,
            tag_keys: None,
            versioning_enabled,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketCreatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("bucket")?;
        let field_2 = fields.required("harbor")?;
        let field_3 = fields.optional("lifecycle_rule_ids")?;
        let field_4 = fields.required("object_lock")?;
        let field_5 = fields.optional("object_lock_mode")?;
        let field_6 = fields.optional("object_lock_retention_days")?;
        let field_7 = fields.optional("object_lock_retention_years")?;
        let field_8 = fields.required("origin")?;
        let field_9 = fields.optional("quota_gb")?;
        let field_10 = fields.required("resource_id")?;
        let field_11 = fields.optional("sensitivity")?;
        let field_12 = fields.optional("tag_keys")?;
        let field_13 = fields.required("versioning_enabled")?;
        let field_14 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            bucket: field_1,
            harbor: field_2,
            lifecycle_rule_ids: field_3,
            object_lock: field_4,
            object_lock_mode: field_5,
            object_lock_retention_days: field_6,
            object_lock_retention_years: field_7,
            origin: field_8,
            quota_gb: field_9,
            resource_id: field_10,
            sensitivity: field_11,
            tag_keys: field_12,
            versioning_enabled: field_13,
            zone_id: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketCreatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("bucket", &self.bucket)?;
        out.put("harbor", &self.harbor)?;
        crate::models::codec::put_some(out, "lifecycle_rule_ids", &self.lifecycle_rule_ids)?;
        out.put("object_lock", &self.object_lock)?;
        crate::models::codec::put_some(out, "object_lock_mode", &self.object_lock_mode)?;
        crate::models::codec::put_some(
            out,
            "object_lock_retention_days",
            &self.object_lock_retention_days,
        )?;
        crate::models::codec::put_some(
            out,
            "object_lock_retention_years",
            &self.object_lock_retention_years,
        )?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "quota_gb", &self.quota_gb)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "sensitivity", &self.sensitivity)?;
        crate::models::codec::put_some(out, "tag_keys", &self.tag_keys)?;
        out.put("versioning_enabled", &self.versioning_enabled)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketCreatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketCreatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
