// this file is @generated
use super::scoped_bucket_request::ScopedBucketRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct IssueScopedS3KeyRequest {
    pub label: Option<Option<String>>,

    /// The S3 verbs to grant, shared across every bucket in `scopes`, as
    /// permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset
    /// of the data-plane verbs; control-plane verbs are refused.
    pub permissions: Vec<String>,

    /// The buckets (and, per bucket, optional prefixes within it) the key is
    /// confined to. At least one is required. Every bucket here is resolved
    /// under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment)
    /// -- one zone, one Ceph tenant -- so they must all live in that one zone;
    /// the frontend enforces this by only offering same-zone buckets.
    pub scopes: Vec<ScopedBucketRequest>,

    pub zone_id: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssueScopedS3KeyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(permissions: Vec<String>, scopes: Vec<ScopedBucketRequest>) -> Self {
        Self {
            label: None,
            permissions,
            scopes,
            zone_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `label`.
    #[must_use]
    pub fn label(mut self, label: impl Into<String>) -> Self {
        self.label = Some(Some(label.into()));
        self
    }

    /// Sends `label` as `null`, clearing it.
    #[must_use]
    pub fn clear_label(mut self) -> Self {
        self.label = Some(None);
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

impl crate::models::codec::Decode for IssueScopedS3KeyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("label")?;
        let field_1 = fields.required("permissions")?;
        let field_2 = fields.required("scopes")?;
        let field_3 = fields.nullable("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            permissions: field_1,
            scopes: field_2,
            zone_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssueScopedS3KeyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "label", &self.label)?;
        out.put("permissions", &self.permissions)?;
        out.put("scopes", &self.scopes)?;
        crate::models::codec::put_some(out, "zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssueScopedS3KeyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssueScopedS3KeyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
