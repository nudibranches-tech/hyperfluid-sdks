// this file is @generated
use serde::{Deserialize, Serialize};

use super::agent_request_kind::AgentRequestKind;

/// Audit payload for a request made of the agent inside a dev workstation.
///
/// The prompt is stored verbatim. Unlike terminal input there is no echo to
/// correlate and no password prompt to protect against: this text was typed
/// into a chat box and sent to a third-party model, so recording it discloses
/// nothing to the organization that the model provider was not already given.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationAgentRequestLog {
    /// opencode agent/mode the turn ran under (`build`, `plan`…).
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model: Option<String>,

    /// Also `resource_id`, so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches these rows.
    pub resource_id: String,

    /// opencode session the turn belongs to. `None` for a request that is not
    /// session-scoped.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub session_id: Option<String>,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationAgentRequestLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attachment_count: i32,
        content: impl Into<String>,
        content_truncated: bool,
        kind: AgentRequestKind,
        resource_id: impl Into<String>,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            agent: None,
            attachment_count,
            content: content.into(),
            content_truncated,
            kind,
            model: None,
            resource_id: resource_id.into(),
            session_id: None,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}
