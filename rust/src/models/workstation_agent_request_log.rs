// this file is @generated
use super::agent_request_kind::AgentRequestKind;

/// Audit payload for a request made of the agent inside a dev workstation.
///
/// The prompt is stored verbatim. Unlike terminal input there is no echo to
/// correlate and no password prompt to protect against: this text was typed
/// into a chat box and sent to a third-party model, so recording it discloses
/// nothing to the organization that the model provider was not already given.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationAgentRequestLog {
    /// opencode agent/mode the turn ran under (`build`, `plan`…).
    pub agent: Option<String>,

    /// Images attached to the turn. The count is audit signal; the bytes are
    /// never recorded, since a screenshot store is not what was asked for and
    /// would dwarf everything else in the table.
    pub attachment_count: i32,

    /// What the user asked, truncated to [`MAX_RECORDED_PROMPT_CHARS`].
    pub content: String,

    pub content_truncated: bool,

    pub kind: AgentRequestKind,

    /// `providerID/modelID` the turn was sent to.
    pub model: Option<String>,

    /// Also `resource_id`, so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches these rows.
    pub resource_id: String,

    /// opencode session the turn belongs to. `None` for a request that is not
    /// session-scoped.
    pub session_id: Option<String>,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationAgentRequestLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attachment_count: i32,
        content: impl Into<String>,
        content_truncated: bool,
        kind: impl Into<AgentRequestKind>,
        resource_id: impl Into<String>,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            agent: None,
            attachment_count,
            content: content.into(),
            content_truncated,
            kind: kind.into(),
            model: None,
            resource_id: resource_id.into(),
            session_id: None,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationAgentRequestLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("agent")?;
        let field_1 = fields.required("attachment_count")?;
        let field_2 = fields.required("content")?;
        let field_3 = fields.required("content_truncated")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.optional("model")?;
        let field_6 = fields.required("resource_id")?;
        let field_7 = fields.optional("session_id")?;
        let field_8 = fields.required("workstation_id")?;
        let field_9 = fields.required("workstation_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent: field_0,
            attachment_count: field_1,
            content: field_2,
            content_truncated: field_3,
            kind: field_4,
            model: field_5,
            resource_id: field_6,
            session_id: field_7,
            workstation_id: field_8,
            workstation_name: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationAgentRequestLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent", &self.agent)?;
        out.put("attachment_count", &self.attachment_count)?;
        out.put("content", &self.content)?;
        out.put("content_truncated", &self.content_truncated)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "session_id", &self.session_id)?;
        out.put("workstation_id", &self.workstation_id)?;
        out.put("workstation_name", &self.workstation_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationAgentRequestLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationAgentRequestLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
