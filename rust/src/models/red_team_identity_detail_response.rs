// this file is @generated
use super::{
    red_team_finding_response::RedTeamFindingResponse,
    red_team_identity_response::RedTeamIdentityResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamIdentityDetailResponse {
    pub identity: RedTeamIdentityResponse,

    /// The identity's record in every tracked run that reported it, newest
    /// first.
    pub occurrences: Vec<RedTeamFindingResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamIdentityDetailResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        identity: RedTeamIdentityResponse,
        occurrences: Vec<RedTeamFindingResponse>,
    ) -> Self {
        Self {
            identity,
            occurrences,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamIdentityDetailResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("identity")?;
        let field_1 = fields.required("occurrences")?;
        let rest = fields.rest()?;
        Ok(Self {
            identity: field_0,
            occurrences: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamIdentityDetailResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("identity", &self.identity)?;
        out.put("occurrences", &self.occurrences)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamIdentityDetailResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamIdentityDetailResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
