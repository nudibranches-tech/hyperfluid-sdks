// this file is @generated
use super::{
    bucket_option_unavailable::BucketOptionUnavailable,
    bucket_versioning_setting::BucketVersioningSetting,
    bucket_versioning_status::BucketVersioningStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketVersioningResponse {
    /// Whether versioning can be changed on this bucket.
    pub available: bool,

    /// Bytes held by versions that are no longer the current one, as of the
    /// last usage sweep. Absent while no recent reading exists.
    pub noncurrent_bytes: Option<i64>,

    pub pending: Option<BucketVersioningSetting>,

    pub status: BucketVersioningStatus,

    pub unavailable_reason: Option<BucketOptionUnavailable>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketVersioningResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(available: bool, status: impl Into<BucketVersioningStatus>) -> Self {
        Self {
            available,
            noncurrent_bytes: None,
            pending: None,
            status: status.into(),
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketVersioningResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.optional("noncurrent_bytes")?;
        let field_2 = fields.optional("pending")?;
        let field_3 = fields.required("status")?;
        let field_4 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            noncurrent_bytes: field_1,
            pending: field_2,
            status: field_3,
            unavailable_reason: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketVersioningResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "noncurrent_bytes", &self.noncurrent_bytes)?;
        crate::models::codec::put_some(out, "pending", &self.pending)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketVersioningResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketVersioningResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
