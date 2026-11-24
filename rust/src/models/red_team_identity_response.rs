// this file is @generated
use super::{
    red_team_severity::RedTeamSeverity, red_team_triage_state::RedTeamTriageState, verdict::Verdict,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamIdentityResponse {
    /// The latest complete, unscoped tracked run of the repository did not
    /// report this finding. Absence is never "fixed": only a member closes a
    /// finding (D9).
    pub absent_from_last_complete_run: bool,

    pub accepted_until: Option<chrono::DateTime<chrono::Utc>>,

    pub fingerprint: String,

    pub first_seen_run_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub last_overall_severity: Option<RedTeamSeverity>,

    pub last_seen_run_id: uuid::Uuid,

    pub last_verdict: Verdict,

    pub owner_validated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// A member validated this `needs_validation` lead by following its
    /// plan. The verdict the audit produced is unchanged.
    pub owner_validated_by: Option<uuid::Uuid>,

    pub repository_id: uuid::Uuid,

    pub title: String,

    pub triage_at: Option<chrono::DateTime<chrono::Utc>>,

    pub triage_by: Option<uuid::Uuid>,

    /// The reason of the last triage change, as the member wrote it
    /// (scrubbed). The full trail is `GET /findings/{identity_id}/events`.
    pub triage_reason: Option<String>,

    pub triage_state: Option<RedTeamTriageState>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamIdentityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        absent_from_last_complete_run: bool,
        fingerprint: impl Into<String>,
        first_seen_run_id: uuid::Uuid,
        id: uuid::Uuid,
        last_seen_run_id: uuid::Uuid,
        last_verdict: impl Into<Verdict>,
        repository_id: uuid::Uuid,
        title: impl Into<String>,
    ) -> Self {
        Self {
            absent_from_last_complete_run,
            accepted_until: None,
            fingerprint: fingerprint.into(),
            first_seen_run_id,
            id,
            last_overall_severity: None,
            last_seen_run_id,
            last_verdict: last_verdict.into(),
            owner_validated_at: None,
            owner_validated_by: None,
            repository_id,
            title: title.into(),
            triage_at: None,
            triage_by: None,
            triage_reason: None,
            triage_state: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamIdentityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("absent_from_last_complete_run")?;
        let field_1 = fields.optional("accepted_until")?;
        let field_2 = fields.required("fingerprint")?;
        let field_3 = fields.required("first_seen_run_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("last_overall_severity")?;
        let field_6 = fields.required("last_seen_run_id")?;
        let field_7 = fields.required("last_verdict")?;
        let field_8 = fields.optional("owner_validated_at")?;
        let field_9 = fields.optional("owner_validated_by")?;
        let field_10 = fields.required("repository_id")?;
        let field_11 = fields.required("title")?;
        let field_12 = fields.optional("triage_at")?;
        let field_13 = fields.optional("triage_by")?;
        let field_14 = fields.optional("triage_reason")?;
        let field_15 = fields.optional("triage_state")?;
        let rest = fields.rest()?;
        Ok(Self {
            absent_from_last_complete_run: field_0,
            accepted_until: field_1,
            fingerprint: field_2,
            first_seen_run_id: field_3,
            id: field_4,
            last_overall_severity: field_5,
            last_seen_run_id: field_6,
            last_verdict: field_7,
            owner_validated_at: field_8,
            owner_validated_by: field_9,
            repository_id: field_10,
            title: field_11,
            triage_at: field_12,
            triage_by: field_13,
            triage_reason: field_14,
            triage_state: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamIdentityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put(
            "absent_from_last_complete_run",
            &self.absent_from_last_complete_run,
        )?;
        crate::models::codec::put_some(out, "accepted_until", &self.accepted_until)?;
        out.put("fingerprint", &self.fingerprint)?;
        out.put("first_seen_run_id", &self.first_seen_run_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_overall_severity", &self.last_overall_severity)?;
        out.put("last_seen_run_id", &self.last_seen_run_id)?;
        out.put("last_verdict", &self.last_verdict)?;
        crate::models::codec::put_some(out, "owner_validated_at", &self.owner_validated_at)?;
        crate::models::codec::put_some(out, "owner_validated_by", &self.owner_validated_by)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("title", &self.title)?;
        crate::models::codec::put_some(out, "triage_at", &self.triage_at)?;
        crate::models::codec::put_some(out, "triage_by", &self.triage_by)?;
        crate::models::codec::put_some(out, "triage_reason", &self.triage_reason)?;
        crate::models::codec::put_some(out, "triage_state", &self.triage_state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamIdentityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamIdentityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
