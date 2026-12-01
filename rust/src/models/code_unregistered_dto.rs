// this file is @generated
use super::{
    code_session_condition_dto::CodeSessionConditionDto,
    code_unregistered_state::CodeUnregisteredState,
};

/// A session of the caller's without a console id: still waiting for the
/// operator to register it, or refused (an owner it does not resolve, a CR
/// outside its environment's namespace…). It is addressed by its CR name under
/// `/sessions/by-name/{name}`, for deletion and, once refused, retry only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeUnregisteredDto {
    pub conditions: Vec<CodeSessionConditionDto>,

    /// What the operator reported, when it wrote something.
    pub message: Option<String>,

    /// Its last activity is under two minutes old (the server's clock): a
    /// pending one is worth polling for.
    pub recent: bool,

    /// A retry was requested and the operator has not acted on it yet (for
    /// at most two minutes).
    pub retry_pending: bool,

    pub state: CodeUnregisteredState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeUnregisteredDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditions: Vec<CodeSessionConditionDto>,
        recent: bool,
        retry_pending: bool,
        state: impl Into<CodeUnregisteredState>,
    ) -> Self {
        Self {
            conditions,
            message: None,
            recent,
            retry_pending,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeUnregisteredDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("conditions")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("recent")?;
        let field_3 = fields.required("retry_pending")?;
        let field_4 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            message: field_1,
            recent: field_2,
            retry_pending: field_3,
            state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeUnregisteredDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("recent", &self.recent)?;
        out.put("retry_pending", &self.retry_pending)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeUnregisteredDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeUnregisteredDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
