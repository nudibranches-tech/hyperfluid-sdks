// this file is @generated
use super::{quota_resource_type::QuotaResourceType, quota_status::QuotaStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QuotaUsageItemResponse {
    pub current: i64,

    pub limit: i64,

    /// Usage percentage (0-100+), -1 if unlimited
    pub percentage: f64,

    pub resource_type: QuotaResourceType,

    pub status: QuotaStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuotaUsageItemResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: i64,
        limit: i64,
        percentage: f64,
        resource_type: impl Into<QuotaResourceType>,
        status: impl Into<QuotaStatus>,
    ) -> Self {
        Self {
            current,
            limit,
            percentage,
            resource_type: resource_type.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuotaUsageItemResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.required("limit")?;
        let field_2 = fields.required("percentage")?;
        let field_3 = fields.required("resource_type")?;
        let field_4 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            limit: field_1,
            percentage: field_2,
            resource_type: field_3,
            status: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuotaUsageItemResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        out.put("limit", &self.limit)?;
        out.put("percentage", &self.percentage)?;
        out.put("resource_type", &self.resource_type)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuotaUsageItemResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuotaUsageItemResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
