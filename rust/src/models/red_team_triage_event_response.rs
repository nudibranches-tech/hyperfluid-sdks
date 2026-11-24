// this file is @generated
use super::{
    red_team_triage_actor_kind::RedTeamTriageActorKind,
    red_team_triage_event_kind::RedTeamTriageEventKind, red_team_triage_state::RedTeamTriageState,
    verdict::Verdict,
};

/// One event of an identity's triage trail.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamTriageEventResponse {
    pub accepted_until: Option<chrono::DateTime<chrono::Utc>>,

    /// The member, for `user` and `service_account`; absent for a run or the
    /// sweep.
    pub actor_id: Option<uuid::Uuid>,

    pub actor_kind: RedTeamTriageActorKind,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub from_state: Option<RedTeamTriageState>,

    pub from_verdict: Option<Verdict>,

    pub id: uuid::Uuid,

    pub identity_id: uuid::Uuid,

    pub kind: RedTeamTriageEventKind,

    pub reason: Option<String>,

    /// The run, for `reopen` and `verdict_change`.
    pub run_id: Option<uuid::Uuid>,

    pub to_state: RedTeamTriageState,

    pub to_verdict: Option<Verdict>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamTriageEventResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<RedTeamTriageActorKind>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        identity_id: uuid::Uuid,
        kind: impl Into<RedTeamTriageEventKind>,
        to_state: impl Into<RedTeamTriageState>,
    ) -> Self {
        Self {
            accepted_until: None,
            actor_id: None,
            actor_kind: actor_kind.into(),
            created_at,
            from_state: None,
            from_verdict: None,
            id,
            identity_id,
            kind: kind.into(),
            reason: None,
            run_id: None,
            to_state: to_state.into(),
            to_verdict: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamTriageEventResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accepted_until")?;
        let field_1 = fields.optional("actor_id")?;
        let field_2 = fields.required("actor_kind")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("from_state")?;
        let field_5 = fields.optional("from_verdict")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("identity_id")?;
        let field_8 = fields.required("kind")?;
        let field_9 = fields.optional("reason")?;
        let field_10 = fields.optional("run_id")?;
        let field_11 = fields.required("to_state")?;
        let field_12 = fields.optional("to_verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_until: field_0,
            actor_id: field_1,
            actor_kind: field_2,
            created_at: field_3,
            from_state: field_4,
            from_verdict: field_5,
            id: field_6,
            identity_id: field_7,
            kind: field_8,
            reason: field_9,
            run_id: field_10,
            to_state: field_11,
            to_verdict: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamTriageEventResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accepted_until", &self.accepted_until)?;
        crate::models::codec::put_some(out, "actor_id", &self.actor_id)?;
        out.put("actor_kind", &self.actor_kind)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "from_state", &self.from_state)?;
        crate::models::codec::put_some(out, "from_verdict", &self.from_verdict)?;
        out.put("id", &self.id)?;
        out.put("identity_id", &self.identity_id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "run_id", &self.run_id)?;
        out.put("to_state", &self.to_state)?;
        crate::models::codec::put_some(out, "to_verdict", &self.to_verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamTriageEventResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamTriageEventResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
