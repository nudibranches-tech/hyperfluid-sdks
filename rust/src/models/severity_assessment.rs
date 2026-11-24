// this file is @generated
use super::{red_team_severity::RedTeamSeverity, scored_reason::ScoredReason};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SeverityAssessment {
    pub impact: ScoredReason,

    pub likelihood: ScoredReason,

    pub overall_severity: RedTeamSeverity,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SeverityAssessment {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        impact: ScoredReason,
        likelihood: ScoredReason,
        overall_severity: impl Into<RedTeamSeverity>,
    ) -> Self {
        Self {
            impact,
            likelihood,
            overall_severity: overall_severity.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SeverityAssessment {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("impact")?;
        let field_1 = fields.required("likelihood")?;
        let field_2 = fields.required("overall_severity")?;
        let rest = fields.rest()?;
        Ok(Self {
            impact: field_0,
            likelihood: field_1,
            overall_severity: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SeverityAssessment {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("impact", &self.impact)?;
        out.put("likelihood", &self.likelihood)?;
        out.put("overall_severity", &self.overall_severity)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SeverityAssessment {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SeverityAssessment {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
