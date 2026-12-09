// this file is @generated
use super::executor_kind::ExecutorKind;

/// Who does a Task: the AI, or a named person.
#[derive(Clone, Debug, PartialEq)]
pub struct TaskExecutor {
    pub kind: ExecutorKind,

    pub user_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TaskExecutor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<ExecutorKind>) -> Self {
        Self {
            kind: kind.into(),
            user_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `user_id`.
    #[must_use]
    pub fn user_id(mut self, user_id: impl Into<uuid::Uuid>) -> Self {
        self.user_id = Some(user_id.into());
        self
    }
}

impl crate::models::codec::Decode for TaskExecutor {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            user_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TaskExecutor {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TaskExecutor {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TaskExecutor {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
