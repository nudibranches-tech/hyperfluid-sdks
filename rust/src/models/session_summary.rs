// this file is @generated
use super::session_workspace::SessionWorkspace;

/// A session row for the chat session rail. `title` is whatever opencode
/// stored at create time — for our sessions that is the agent preset name
/// (e.g. "Code Helper"), so the rail reads as a list of named conversations
/// instead of opaque ids.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SessionSummary {
    /// opencode works on the session now (`GET /session/status`): the rail keeps the list fresh
    /// while one does, so a session started meanwhile outside this chat appears. Absent
    /// when idle, or when opencode's status could not be read.
    pub busy: Option<bool>,

    /// ISO-8601 created timestamp from opencode's `time.created` (epoch ms).
    pub created_at: String,

    pub directory: Option<String>,

    /// Opencode session id (`ses_...`).
    pub id: String,

    /// Parent session id when this is a `task` sub-agent's child session
    /// (opencode's `parentID`). Lets the frontend scope prompts to a session's
    /// family and keep child sessions out of the rail.
    pub parent_id: Option<String>,

    /// Human title set at create time; empty if opencode had none.
    pub title: String,

    pub workspace: Option<SessionWorkspace>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SessionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: impl Into<String>,
        id: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            busy: None,
            created_at: created_at.into(),
            directory: None,
            id: id.into(),
            parent_id: None,
            title: title.into(),
            workspace: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SessionSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("busy")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("directory")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("parent_id")?;
        let field_5 = fields.required("title")?;
        let field_6 = fields.optional("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            busy: field_0,
            created_at: field_1,
            directory: field_2,
            id: field_3,
            parent_id: field_4,
            title: field_5,
            workspace: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SessionSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "busy", &self.busy)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "directory", &self.directory)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "parent_id", &self.parent_id)?;
        out.put("title", &self.title)?;
        crate::models::codec::put_some(out, "workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SessionSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SessionSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
