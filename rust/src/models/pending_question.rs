// this file is @generated
use serde::{Deserialize, Serialize};

use super::question_info::QuestionInfo;

/// One opencode question request that is CURRENTLY pending (awaiting the
/// user's answers), normalized like `PendingPermission`. The list endpoint
/// returns ALL pending requests across ALL sessions of the workstation so the
/// browser can reconcile prompts it never saw on the socket.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PendingQuestion {
    /// The asking tool call's id (`call_...`); matches the message part's
    /// `call_id` so the UI can render the prompt inline in the thread.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub call_id: Option<String>,

    /// Opencode question request id (`que_...`); reply via the
    /// `.../questions/{rid}/reply` route.
    pub id: String,

    /// Message the asking `question` tool call belongs to (`msg_...`), when
    /// opencode linked the request to a tool call.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub message_id: Option<String>,

    /// The questions to put to the user, in order.
    pub questions: Vec<QuestionInfo>,

    /// Opencode session id (`ses_...`) the request belongs to.
    pub session_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PendingQuestion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        questions: Vec<QuestionInfo>,
        session_id: impl Into<String>,
    ) -> Self {
        Self {
            call_id: None,
            id: id.into(),
            message_id: None,
            questions,
            session_id: session_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}
