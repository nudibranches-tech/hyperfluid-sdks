// this file is @generated
use super::red_team_severity::RedTeamSeverity;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScoredReason {
    pub reason: String,

    pub score: RedTeamSeverity,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScoredReason {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(reason: impl Into<String>, score: impl Into<RedTeamSeverity>) -> Self {
        Self {
            reason: reason.into(),
            score: score.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScoredReason {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("reason")?;
        let field_1 = fields.required("score")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            score: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScoredReason {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("reason", &self.reason)?;
        out.put("score", &self.score)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScoredReason {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScoredReason {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
