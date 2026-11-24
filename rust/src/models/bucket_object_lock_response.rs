// this file is @generated
use super::{
    bucket_object_lock_status::BucketObjectLockStatus,
    bucket_option_unavailable::BucketOptionUnavailable,
    default_retention_input::DefaultRetentionInput,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketObjectLockResponse {
    /// Whether the default retention can be changed now.
    pub available: bool,

    pub default_retention: Option<DefaultRetentionInput>,

    /// Whether Hyperfluid manages this bucket's lock (it was created locked
    /// through Hyperfluid); a lock set outside Hyperfluid is shown, not
    /// changed.
    pub managed: bool,

    /// The retention asked for differs from what the backend holds yet.
    pub pending: bool,

    pub status: BucketObjectLockStatus,

    pub unavailable_reason: Option<BucketOptionUnavailable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketObjectLockResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        managed: bool,
        pending: bool,
        status: impl Into<BucketObjectLockStatus>,
    ) -> Self {
        Self {
            available,
            default_retention: None,
            managed,
            pending,
            status: status.into(),
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketObjectLockResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("default_retention")?;
        let field_2 = fields.required("managed")?;
        let field_3 = fields.required("pending")?;
        let field_4 = fields.required("status")?;
        let field_5 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            default_retention: field_1,
            managed: field_2,
            pending: field_3,
            status: field_4,
            unavailable_reason: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketObjectLockResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "default_retention", &self.default_retention)?;
        out.put("managed", &self.managed)?;
        out.put("pending", &self.pending)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketObjectLockResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketObjectLockResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
