// this file is @generated
use super::question_info::QuestionInfo;

/// One opencode question request that is CURRENTLY pending (awaiting the
/// user's answers), normalized like `PendingPermission`. The list endpoint
/// returns ALL pending requests across ALL sessions of the workstation so the
/// browser can reconcile prompts it never saw on the socket.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PendingQuestion {
    /// The asking tool call's id (`call_...`); matches the message part's
    /// `call_id` so the UI can render the prompt inline in the thread.
    pub call_id: Option<String>,

    /// Opencode question request id (`que_...`); reply via the
    /// `.../questions/{rid}/reply` route.
    pub id: String,

    /// Message the asking `question` tool call belongs to (`msg_...`), when
    /// opencode linked the request to a tool call.
    pub message_id: Option<String>,

    /// The questions to put to the user, in order.
    pub questions: Vec<QuestionInfo>,

    /// Opencode session id (`ses_...`) the request belongs to.
    pub session_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for PendingQuestion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("call_id")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("message_id")?;
        let field_3 = fields.required("questions")?;
        let field_4 = fields.required("session_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            call_id: field_0,
            id: field_1,
            message_id: field_2,
            questions: field_3,
            session_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PendingQuestion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "call_id", &self.call_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "message_id", &self.message_id)?;
        out.put("questions", &self.questions)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PendingQuestion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PendingQuestion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
