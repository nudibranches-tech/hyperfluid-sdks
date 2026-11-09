// this file is @generated
use super::{quota_capacity_dimension::QuotaCapacityDimension, quota_status::QuotaStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CapacityUsageItemResponse {
    pub current: i64,

    pub dimension: QuotaCapacityDimension,

    pub limit: i64,

    /// Usage percentage (0-100+) based on post-admission value (current + requested),
    /// or -1 if unlimited (limit < 0).
    pub percentage: f64,

    pub requested: i64,

    pub status: QuotaStatus,

    /// Canonical display unit for the dimension's values (millicores / MiB / GiB).
    pub unit: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CapacityUsageItemResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: i64,
        dimension: impl Into<QuotaCapacityDimension>,
        limit: i64,
        percentage: f64,
        requested: i64,
        status: impl Into<QuotaStatus>,
        unit: impl Into<String>,
    ) -> Self {
        Self {
            current,
            dimension: dimension.into(),
            limit,
            percentage,
            requested,
            status: status.into(),
            unit: unit.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CapacityUsageItemResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.required("dimension")?;
        let field_2 = fields.required("limit")?;
        let field_3 = fields.required("percentage")?;
        let field_4 = fields.required("requested")?;
        let field_5 = fields.required("status")?;
        let field_6 = fields.required("unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            dimension: field_1,
            limit: field_2,
            percentage: field_3,
            requested: field_4,
            status: field_5,
            unit: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CapacityUsageItemResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        out.put("dimension", &self.dimension)?;
        out.put("limit", &self.limit)?;
        out.put("percentage", &self.percentage)?;
        out.put("requested", &self.requested)?;
        out.put("status", &self.status)?;
        out.put("unit", &self.unit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CapacityUsageItemResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CapacityUsageItemResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
