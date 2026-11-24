// this file is @generated
use super::red_team_coverage_counts::RedTeamCoverageCounts;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamCoverageSummaryResponse {
    pub coverage: RedTeamCoverageCounts,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamCoverageSummaryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(coverage: RedTeamCoverageCounts, run_id: uuid::Uuid) -> Self {
        Self {
            coverage,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamCoverageSummaryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("coverage")?;
        let field_1 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            coverage: field_0,
            run_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamCoverageSummaryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("coverage", &self.coverage)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamCoverageSummaryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamCoverageSummaryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
