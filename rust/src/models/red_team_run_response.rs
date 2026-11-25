// this file is @generated
use super::{
    red_team_incomplete_reason::RedTeamIncompleteReason, red_team_lineage::RedTeamLineage,
    red_team_principal_kind::RedTeamPrincipalKind, red_team_prior_context::RedTeamPriorContext,
    red_team_profile::RedTeamProfile, red_team_run_activity_response::RedTeamRunActivityResponse,
    red_team_run_failure::RedTeamRunFailure,
    red_team_run_progress_response::RedTeamRunProgressResponse,
    red_team_run_state::RedTeamRunState, red_team_run_summary::RedTeamRunSummary,
    red_team_run_trigger::RedTeamRunTrigger,
};

/// One run, as `red_team:read` sees it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunResponse {
    pub activity: Option<RedTeamRunActivityResponse>,

    pub agents_spent: Option<i32>,

    pub budget_requested: Option<i32>,

    pub budget_resolved: Option<i32>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub deadline_at: chrono::DateTime<chrono::Utc>,

    pub failure_reason: Option<RedTeamRunFailure>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub image_resolved: Option<String>,

    pub incomplete_reason: Option<RedTeamIncompleteReason>,

    pub key_revoked: bool,

    pub lineage: RedTeamLineage,

    pub model_requested: Option<String>,

    pub model_resolved: Option<String>,

    pub organization_id: uuid::Uuid,

    pub prior_context: RedTeamPriorContext,

    pub profile: RedTeamProfile,

    pub progress: Option<RedTeamRunProgressResponse>,

    /// Absent: the repository's tracked ref.
    pub r#ref: Option<String>,

    pub repository_id: uuid::Uuid,

    pub requested_by: uuid::Uuid,

    pub requested_by_kind: RedTeamPrincipalKind,

    pub scope_diff_base: Option<String>,

    /// Empty on a re-test: its scope is the file paths of a finding record,
    /// which only `red_team:findings_read` reads.
    pub scope_paths: Vec<String>,

    pub skill_commit: Option<String>,

    pub skill_commit_mismatch: Option<bool>,

    /// The commit the clone step reported (hex).
    pub source_commit: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: RedTeamRunState,

    pub summary: Option<RedTeamRunSummary>,

    pub trigger: RedTeamRunTrigger,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        deadline_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        key_revoked: bool,
        lineage: impl Into<RedTeamLineage>,
        organization_id: uuid::Uuid,
        prior_context: impl Into<RedTeamPriorContext>,
        profile: impl Into<RedTeamProfile>,
        repository_id: uuid::Uuid,
        requested_by: uuid::Uuid,
        requested_by_kind: impl Into<RedTeamPrincipalKind>,
        scope_paths: Vec<String>,
        status: impl Into<RedTeamRunState>,
        trigger: impl Into<RedTeamRunTrigger>,
    ) -> Self {
        Self {
            activity: None,
            agents_spent: None,
            budget_requested: None,
            budget_resolved: None,
            created_at,
            deadline_at,
            failure_reason: None,
            finished_at: None,
            harbor_id,
            id,
            image_resolved: None,
            incomplete_reason: None,
            key_revoked,
            lineage: lineage.into(),
            model_requested: None,
            model_resolved: None,
            organization_id,
            prior_context: prior_context.into(),
            profile: profile.into(),
            progress: None,
            r#ref: None,
            repository_id,
            requested_by,
            requested_by_kind: requested_by_kind.into(),
            scope_diff_base: None,
            scope_paths,
            skill_commit: None,
            skill_commit_mismatch: None,
            source_commit: None,
            started_at: None,
            status: status.into(),
            summary: None,
            trigger: trigger.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("activity")?;
        let field_1 = fields.optional("agents_spent")?;
        let field_2 = fields.optional("budget_requested")?;
        let field_3 = fields.optional("budget_resolved")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.required("deadline_at")?;
        let field_6 = fields.optional("failure_reason")?;
        let field_7 = fields.optional("finished_at")?;
        let field_8 = fields.required("harbor_id")?;
        let field_9 = fields.required("id")?;
        let field_10 = fields.optional("image_resolved")?;
        let field_11 = fields.optional("incomplete_reason")?;
        let field_12 = fields.required("key_revoked")?;
        let field_13 = fields.required("lineage")?;
        let field_14 = fields.optional("model_requested")?;
        let field_15 = fields.optional("model_resolved")?;
        let field_16 = fields.required("organization_id")?;
        let field_17 = fields.required("prior_context")?;
        let field_18 = fields.required("profile")?;
        let field_19 = fields.optional("progress")?;
        let field_20 = fields.optional("ref")?;
        let field_21 = fields.required("repository_id")?;
        let field_22 = fields.required("requested_by")?;
        let field_23 = fields.required("requested_by_kind")?;
        let field_24 = fields.optional("scope_diff_base")?;
        let field_25 = fields.required("scope_paths")?;
        let field_26 = fields.optional("skill_commit")?;
        let field_27 = fields.optional("skill_commit_mismatch")?;
        let field_28 = fields.optional("source_commit")?;
        let field_29 = fields.optional("started_at")?;
        let field_30 = fields.required("status")?;
        let field_31 = fields.optional("summary")?;
        let field_32 = fields.required("trigger")?;
        let rest = fields.rest()?;
        Ok(Self {
            activity: field_0,
            agents_spent: field_1,
            budget_requested: field_2,
            budget_resolved: field_3,
            created_at: field_4,
            deadline_at: field_5,
            failure_reason: field_6,
            finished_at: field_7,
            harbor_id: field_8,
            id: field_9,
            image_resolved: field_10,
            incomplete_reason: field_11,
            key_revoked: field_12,
            lineage: field_13,
            model_requested: field_14,
            model_resolved: field_15,
            organization_id: field_16,
            prior_context: field_17,
            profile: field_18,
            progress: field_19,
            r#ref: field_20,
            repository_id: field_21,
            requested_by: field_22,
            requested_by_kind: field_23,
            scope_diff_base: field_24,
            scope_paths: field_25,
            skill_commit: field_26,
            skill_commit_mismatch: field_27,
            source_commit: field_28,
            started_at: field_29,
            status: field_30,
            summary: field_31,
            trigger: field_32,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "activity", &self.activity)?;
        crate::models::codec::put_some(out, "agents_spent", &self.agents_spent)?;
        crate::models::codec::put_some(out, "budget_requested", &self.budget_requested)?;
        crate::models::codec::put_some(out, "budget_resolved", &self.budget_resolved)?;
        out.put("created_at", &self.created_at)?;
        out.put("deadline_at", &self.deadline_at)?;
        crate::models::codec::put_some(out, "failure_reason", &self.failure_reason)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "image_resolved", &self.image_resolved)?;
        crate::models::codec::put_some(out, "incomplete_reason", &self.incomplete_reason)?;
        out.put("key_revoked", &self.key_revoked)?;
        out.put("lineage", &self.lineage)?;
        crate::models::codec::put_some(out, "model_requested", &self.model_requested)?;
        crate::models::codec::put_some(out, "model_resolved", &self.model_resolved)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("prior_context", &self.prior_context)?;
        out.put("profile", &self.profile)?;
        crate::models::codec::put_some(out, "progress", &self.progress)?;
        crate::models::codec::put_some(out, "ref", &self.r#ref)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("requested_by", &self.requested_by)?;
        out.put("requested_by_kind", &self.requested_by_kind)?;
        crate::models::codec::put_some(out, "scope_diff_base", &self.scope_diff_base)?;
        out.put("scope_paths", &self.scope_paths)?;
        crate::models::codec::put_some(out, "skill_commit", &self.skill_commit)?;
        crate::models::codec::put_some(out, "skill_commit_mismatch", &self.skill_commit_mismatch)?;
        crate::models::codec::put_some(out, "source_commit", &self.source_commit)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        out.put("trigger", &self.trigger)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
