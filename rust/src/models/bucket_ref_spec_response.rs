// this file is @generated
use super::bucket_field::BucketField;

/// An env var whose value is one fact about an `HFBucket` of the harbor,
/// resolved by the platform (`valueFrom.bucket`). Listed apart from
/// `secret_refs` so the UI never renders it as a secret-manager entry with an
/// empty name.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketRefSpecResponse {
    /// Name of the bucket in the environment's organization.
    pub bucket_name: String,

    pub env_var_name: String,

    pub field: BucketField,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketRefSpecResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        env_var_name: impl Into<String>,
        field: impl Into<BucketField>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            env_var_name: env_var_name.into(),
            field: field.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketRefSpecResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("env_var_name")?;
        let field_2 = fields.required("field")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            env_var_name: field_1,
            field: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketRefSpecResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("env_var_name", &self.env_var_name)?;
        out.put("field", &self.field)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketRefSpecResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketRefSpecResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
