// this file is @generated
use super::{coverage_status::CoverageStatus, coverage_unit::CoverageUnit};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamCoverageUnitResponse {
    pub coverage_id: String,

    pub status: CoverageStatus,

    pub unit: CoverageUnit,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamCoverageUnitResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        coverage_id: impl Into<String>,
        status: impl Into<CoverageStatus>,
        unit: CoverageUnit,
    ) -> Self {
        Self {
            coverage_id: coverage_id.into(),
            status: status.into(),
            unit,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamCoverageUnitResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("coverage_id")?;
        let field_1 = fields.required("status")?;
        let field_2 = fields.required("unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            coverage_id: field_0,
            status: field_1,
            unit: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamCoverageUnitResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("coverage_id", &self.coverage_id)?;
        out.put("status", &self.status)?;
        out.put("unit", &self.unit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamCoverageUnitResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamCoverageUnitResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
