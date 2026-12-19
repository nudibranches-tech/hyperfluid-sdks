// this file is @generated
use super::code_access_ask_state_dto::CodeAccessAskStateDto;

/// One permission a session's agent asked its owner for, and what became of it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeAccessAsk {
    /// On a decision's answer: the agent could not be told of it, the owner
    /// should write to it.
    pub agent_not_told: Option<bool>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub decided_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The owner's note to the agent.
    pub decision_note: Option<String>,

    /// On a granted ask, the scopes granted, the one asked for or narrower
    /// ones; empty is organization-wide. The access lasts until the session is
    /// deleted.
    pub granted_scopes: Option<Vec<String>>,

    /// Shared by the permissions the agent asked for together.
    pub group_id: uuid::Uuid,

    pub id: uuid::Uuid,

    /// On a pending ask listed by the session's owner who may decide it:
    /// whether they hold the permission on the scope asked for, so they can
    /// give it as asked.
    pub owner_can_grant: Option<bool>,

    /// The permission key (`container_app:read`).
    pub permission: String,

    pub reason: String,

    /// The queued message that resumes the agent with its group's decisions,
    /// until delivered: the agent acknowledges it once it read them itself.
    pub resume_id: Option<uuid::Uuid>,

    /// The scope asked for; absent is organization-wide.
    pub scope: Option<String>,

    pub session_id: uuid::Uuid,

    pub state: CodeAccessAskStateDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeAccessAsk {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        group_id: uuid::Uuid,
        id: uuid::Uuid,
        permission: impl Into<String>,
        reason: impl Into<String>,
        session_id: uuid::Uuid,
        state: impl Into<CodeAccessAskStateDto>,
    ) -> Self {
        Self {
            agent_not_told: None,
            created_at,
            decided_at: None,
            decision_note: None,
            granted_scopes: None,
            group_id,
            id,
            owner_can_grant: None,
            permission: permission.into(),
            reason: reason.into(),
            resume_id: None,
            scope: None,
            session_id,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeAccessAsk {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("agent_not_told")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("decided_at")?;
        let field_3 = fields.optional("decision_note")?;
        let field_4 = fields.optional("granted_scopes")?;
        let field_5 = fields.required("group_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("owner_can_grant")?;
        let field_8 = fields.required("permission")?;
        let field_9 = fields.required("reason")?;
        let field_10 = fields.optional("resume_id")?;
        let field_11 = fields.optional("scope")?;
        let field_12 = fields.required("session_id")?;
        let field_13 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_not_told: field_0,
            created_at: field_1,
            decided_at: field_2,
            decision_note: field_3,
            granted_scopes: field_4,
            group_id: field_5,
            id: field_6,
            owner_can_grant: field_7,
            permission: field_8,
            reason: field_9,
            resume_id: field_10,
            scope: field_11,
            session_id: field_12,
            state: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeAccessAsk {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent_not_told", &self.agent_not_told)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "decided_at", &self.decided_at)?;
        crate::models::codec::put_some(out, "decision_note", &self.decision_note)?;
        crate::models::codec::put_some(out, "granted_scopes", &self.granted_scopes)?;
        out.put("group_id", &self.group_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "owner_can_grant", &self.owner_can_grant)?;
        out.put("permission", &self.permission)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "resume_id", &self.resume_id)?;
        crate::models::codec::put_some(out, "scope", &self.scope)?;
        out.put("session_id", &self.session_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeAccessAsk {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeAccessAsk {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
