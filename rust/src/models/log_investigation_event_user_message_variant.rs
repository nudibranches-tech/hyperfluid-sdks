// this file is @generated
use super::user_message_kind::UserMessageKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventUserMessageVariant {
    pub kind: String,

    pub message_kind: UserMessageKind,

    /// Masked, as the model sees it.
    pub text: String,

    pub turn: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventUserMessageVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        message_kind: impl Into<UserMessageKind>,
        text: impl Into<String>,
        turn: i32,
    ) -> Self {
        Self {
            kind: "user_message".into(),
            message_kind: message_kind.into(),
            text: text.into(),
            turn,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventUserMessageVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("message_kind")?;
        let field_2 = fields.required("text")?;
        let field_3 = fields.required("turn")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            message_kind: field_1,
            text: field_2,
            turn: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventUserMessageVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("message_kind", &self.message_kind)?;
        out.put("text", &self.text)?;
        out.put("turn", &self.turn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventUserMessageVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventUserMessageVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
