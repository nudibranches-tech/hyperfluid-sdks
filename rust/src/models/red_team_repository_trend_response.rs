// this file is @generated
use super::red_team_trend_point::RedTeamTrendPoint;

/// A repository's history: its tracked runs that stored results, newest
/// first. Ad hoc runs never count (D9).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRepositoryTrendResponse {
    pub points: Vec<RedTeamTrendPoint>,

    pub repository_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRepositoryTrendResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(points: Vec<RedTeamTrendPoint>, repository_id: uuid::Uuid) -> Self {
        Self {
            points,
            repository_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRepositoryTrendResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("points")?;
        let field_1 = fields.required("repository_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            points: field_0,
            repository_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRepositoryTrendResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("points", &self.points)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRepositoryTrendResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRepositoryTrendResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
