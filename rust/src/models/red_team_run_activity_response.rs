// this file is @generated
use super::red_team_activity_event_response::RedTeamActivityEventResponse;

/// What a running audit's agents did lately, newest last.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunActivityResponse {
    /// Agents seen so far, the coordinator included.
    pub agents: i32,

    pub events: Vec<RedTeamActivityEventResponse>,

    /// Distinct files read so far.
    pub files_read: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunActivityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(agents: i32, events: Vec<RedTeamActivityEventResponse>, files_read: i32) -> Self {
        Self {
            agents,
            events,
            files_read,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunActivityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agents")?;
        let field_1 = fields.required("events")?;
        let field_2 = fields.required("files_read")?;
        let rest = fields.rest()?;
        Ok(Self {
            agents: field_0,
            events: field_1,
            files_read: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunActivityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agents", &self.agents)?;
        out.put("events", &self.events)?;
        out.put("files_read", &self.files_read)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunActivityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunActivityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
