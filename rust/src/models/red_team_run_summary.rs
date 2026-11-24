// this file is @generated
use super::{
    red_team_coverage_counts::RedTeamCoverageCounts,
    red_team_severity_counts::RedTeamSeverityCounts, red_team_verdict_counts::RedTeamVerdictCounts,
};

/// Counts per verdict, per severity and per coverage status, computed by the
/// console from validated rows (never taken from the bundle). The only shape
/// of a run's results `red_team:read` sees.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunSummary {
    pub coverage: RedTeamCoverageCounts,

    pub secrets_redacted: i64,

    pub severities: RedTeamSeverityCounts,

    pub verdicts: RedTeamVerdictCounts,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        coverage: RedTeamCoverageCounts,
        secrets_redacted: i64,
        severities: RedTeamSeverityCounts,
        verdicts: RedTeamVerdictCounts,
    ) -> Self {
        Self {
            coverage,
            secrets_redacted,
            severities,
            verdicts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("coverage")?;
        let field_1 = fields.required("secrets_redacted")?;
        let field_2 = fields.required("severities")?;
        let field_3 = fields.required("verdicts")?;
        let rest = fields.rest()?;
        Ok(Self {
            coverage: field_0,
            secrets_redacted: field_1,
            severities: field_2,
            verdicts: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("coverage", &self.coverage)?;
        out.put("secrets_redacted", &self.secrets_redacted)?;
        out.put("severities", &self.severities)?;
        out.put("verdicts", &self.verdicts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
