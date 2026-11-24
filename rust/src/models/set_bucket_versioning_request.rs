// this file is @generated
use super::bucket_versioning_request_status::BucketVersioningRequestStatus;

#[derive(Clone, Debug, PartialEq)]
pub struct SetBucketVersioningRequest {
    pub status: BucketVersioningRequestStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetBucketVersioningRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<BucketVersioningRequestStatus>) -> Self {
        Self {
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetBucketVersioningRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            status: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetBucketVersioningRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetBucketVersioningRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetBucketVersioningRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
