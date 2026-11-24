// this file is @generated
use super::{
    red_team_lineage::RedTeamLineage, red_team_profile::RedTeamProfile,
    red_team_run_state::RedTeamRunState,
};

/// The run, as the JSON export describes it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamExportedRun {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The ref the run audited: the requester's, else the tracked one.
    pub git_ref: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub lineage: RedTeamLineage,

    pub profile: RedTeamProfile,

    pub repository_id: uuid::Uuid,

    pub repository_url: String,

    pub skill_commit: Option<String>,

    pub source_commit: Option<String>,

    pub status: RedTeamRunState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamExportedRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        git_ref: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        lineage: impl Into<RedTeamLineage>,
        profile: impl Into<RedTeamProfile>,
        repository_id: uuid::Uuid,
        repository_url: impl Into<String>,
        status: impl Into<RedTeamRunState>,
    ) -> Self {
        Self {
            created_at,
            finished_at: None,
            git_ref: git_ref.into(),
            harbor_id,
            id,
            lineage: lineage.into(),
            profile: profile.into(),
            repository_id,
            repository_url: repository_url.into(),
            skill_commit: None,
            source_commit: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamExportedRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("finished_at")?;
        let field_2 = fields.required("git_ref")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("lineage")?;
        let field_6 = fields.required("profile")?;
        let field_7 = fields.required("repository_id")?;
        let field_8 = fields.required("repository_url")?;
        let field_9 = fields.optional("skill_commit")?;
        let field_10 = fields.optional("source_commit")?;
        let field_11 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            finished_at: field_1,
            git_ref: field_2,
            harbor_id: field_3,
            id: field_4,
            lineage: field_5,
            profile: field_6,
            repository_id: field_7,
            repository_url: field_8,
            skill_commit: field_9,
            source_commit: field_10,
            status: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamExportedRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("git_ref", &self.git_ref)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("lineage", &self.lineage)?;
        out.put("profile", &self.profile)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("repository_url", &self.repository_url)?;
        crate::models::codec::put_some(out, "skill_commit", &self.skill_commit)?;
        crate::models::codec::put_some(out, "source_commit", &self.source_commit)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamExportedRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamExportedRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
