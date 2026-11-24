// this file is @generated
use super::{
    red_team_severity_counts::RedTeamSeverityCounts, red_team_verdict_counts::RedTeamVerdictCounts,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamEnvironmentOverview {
    pub active_runs: i32,

    pub harbor_id: uuid::Uuid,

    pub open_findings: RedTeamVerdictCounts,

    pub open_severities: RedTeamSeverityCounts,

    pub repositories: i32,

    pub runs_this_month: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamEnvironmentOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        active_runs: i32,
        harbor_id: uuid::Uuid,
        open_findings: RedTeamVerdictCounts,
        open_severities: RedTeamSeverityCounts,
        repositories: i32,
        runs_this_month: i32,
    ) -> Self {
        Self {
            active_runs,
            harbor_id,
            open_findings,
            open_severities,
            repositories,
            runs_this_month,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamEnvironmentOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("active_runs")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("open_findings")?;
        let field_3 = fields.required("open_severities")?;
        let field_4 = fields.required("repositories")?;
        let field_5 = fields.required("runs_this_month")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_runs: field_0,
            harbor_id: field_1,
            open_findings: field_2,
            open_severities: field_3,
            repositories: field_4,
            runs_this_month: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamEnvironmentOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("active_runs", &self.active_runs)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("open_findings", &self.open_findings)?;
        out.put("open_severities", &self.open_severities)?;
        out.put("repositories", &self.repositories)?;
        out.put("runs_this_month", &self.runs_this_month)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamEnvironmentOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamEnvironmentOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
