// this file is @generated
use super::{red_team_profile::RedTeamProfile, red_team_schedule_refusal::RedTeamScheduleRefusal};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamScheduleResponse {
    pub budget: Option<i32>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub cron: String,

    pub enabled: bool,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub last_fired_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_refusal: Option<RedTeamScheduleRefusal>,

    pub last_run_id: Option<uuid::Uuid>,

    /// The model each run requests; absent: the platform default.
    pub model: Option<String>,

    pub next_run_at: Option<chrono::DateTime<chrono::Utc>>,

    pub organization_id: uuid::Uuid,

    /// The member the schedule's runs are attributed to.
    pub owned_by: uuid::Uuid,

    pub profile: RedTeamProfile,

    pub repository_id: uuid::Uuid,

    pub scope_paths: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamScheduleResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        cron: impl Into<String>,
        enabled: bool,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        owned_by: uuid::Uuid,
        profile: impl Into<RedTeamProfile>,
        repository_id: uuid::Uuid,
        scope_paths: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            budget: None,
            created_at,
            cron: cron.into(),
            enabled,
            harbor_id,
            id,
            last_fired_at: None,
            last_refusal: None,
            last_run_id: None,
            model: None,
            next_run_at: None,
            organization_id,
            owned_by,
            profile: profile.into(),
            repository_id,
            scope_paths,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamScheduleResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("budget")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("cron")?;
        let field_3 = fields.required("enabled")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.optional("last_fired_at")?;
        let field_7 = fields.optional("last_refusal")?;
        let field_8 = fields.optional("last_run_id")?;
        let field_9 = fields.optional("model")?;
        let field_10 = fields.optional("next_run_at")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.required("owned_by")?;
        let field_13 = fields.required("profile")?;
        let field_14 = fields.required("repository_id")?;
        let field_15 = fields.required("scope_paths")?;
        let field_16 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            created_at: field_1,
            cron: field_2,
            enabled: field_3,
            harbor_id: field_4,
            id: field_5,
            last_fired_at: field_6,
            last_refusal: field_7,
            last_run_id: field_8,
            model: field_9,
            next_run_at: field_10,
            organization_id: field_11,
            owned_by: field_12,
            profile: field_13,
            repository_id: field_14,
            scope_paths: field_15,
            updated_at: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamScheduleResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "budget", &self.budget)?;
        out.put("created_at", &self.created_at)?;
        out.put("cron", &self.cron)?;
        out.put("enabled", &self.enabled)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_fired_at", &self.last_fired_at)?;
        crate::models::codec::put_some(out, "last_refusal", &self.last_refusal)?;
        crate::models::codec::put_some(out, "last_run_id", &self.last_run_id)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "next_run_at", &self.next_run_at)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("owned_by", &self.owned_by)?;
        out.put("profile", &self.profile)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("scope_paths", &self.scope_paths)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamScheduleResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamScheduleResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
