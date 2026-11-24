// this file is @generated
use super::{
    red_team_profile::RedTeamProfile, red_team_run_state::RedTeamRunState,
    red_team_run_summary::RedTeamRunSummary, red_team_run_trigger::RedTeamRunTrigger,
};

/// One tracked run of the repository that stored results.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamTrendPoint {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub profile: RedTeamProfile,

    pub run_id: uuid::Uuid,

    /// A scoped or diff run covered part of the repository: its counts do
    /// not compare with a full run's.
    pub scoped: bool,

    pub source_commit: Option<String>,

    pub status: RedTeamRunState,

    pub summary: Option<RedTeamRunSummary>,

    pub trigger: RedTeamRunTrigger,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamTrendPoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        profile: impl Into<RedTeamProfile>,
        run_id: uuid::Uuid,
        scoped: bool,
        status: impl Into<RedTeamRunState>,
        trigger: impl Into<RedTeamRunTrigger>,
    ) -> Self {
        Self {
            created_at,
            finished_at: None,
            profile: profile.into(),
            run_id,
            scoped,
            source_commit: None,
            status: status.into(),
            summary: None,
            trigger: trigger.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamTrendPoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("finished_at")?;
        let field_2 = fields.required("profile")?;
        let field_3 = fields.required("run_id")?;
        let field_4 = fields.required("scoped")?;
        let field_5 = fields.optional("source_commit")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.optional("summary")?;
        let field_8 = fields.required("trigger")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            finished_at: field_1,
            profile: field_2,
            run_id: field_3,
            scoped: field_4,
            source_commit: field_5,
            status: field_6,
            summary: field_7,
            trigger: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamTrendPoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("profile", &self.profile)?;
        out.put("run_id", &self.run_id)?;
        out.put("scoped", &self.scoped)?;
        crate::models::codec::put_some(out, "source_commit", &self.source_commit)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        out.put("trigger", &self.trigger)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamTrendPoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamTrendPoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
