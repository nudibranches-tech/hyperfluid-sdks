// this file is @generated
use super::{
    capacity_usage_item_response::CapacityUsageItemResponse,
    quota_profile_response::QuotaProfileResponse,
    quota_usage_item_response::QuotaUsageItemResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrganizationQuotaResponse {
    pub capacity: Vec<CapacityUsageItemResponse>,

    pub profile: QuotaProfileResponse,

    pub usage: Vec<QuotaUsageItemResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationQuotaResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capacity: Vec<CapacityUsageItemResponse>,
        profile: QuotaProfileResponse,
        usage: Vec<QuotaUsageItemResponse>,
    ) -> Self {
        Self {
            capacity,
            profile,
            usage,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrganizationQuotaResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capacity")?;
        let field_1 = fields.required("profile")?;
        let field_2 = fields.required("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            capacity: field_0,
            profile: field_1,
            usage: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationQuotaResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capacity", &self.capacity)?;
        out.put("profile", &self.profile)?;
        out.put("usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationQuotaResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationQuotaResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
