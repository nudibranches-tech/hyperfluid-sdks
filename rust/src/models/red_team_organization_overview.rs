// this file is @generated
use super::red_team_environment_overview::RedTeamEnvironmentOverview;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamOrganizationOverview {
    /// One line per environment where the caller holds `red_team:read`.
    pub environments: Vec<RedTeamEnvironmentOverview>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamOrganizationOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(environments: Vec<RedTeamEnvironmentOverview>) -> Self {
        Self {
            environments,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamOrganizationOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("environments")?;
        let rest = fields.rest()?;
        Ok(Self {
            environments: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamOrganizationOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("environments", &self.environments)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamOrganizationOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamOrganizationOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
