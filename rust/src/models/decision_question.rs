// this file is @generated
use super::question_kind::QuestionKind;

#[derive(Clone, Debug, PartialEq)]
pub struct DecisionQuestion {
    /// Optional caller id, echoed back. Unique within a request, 1..=64 chars.
    pub id: Option<String>,

    /// `choice` only (2..=26, unique, 1..=128 chars each). Must be empty for `noul`/`score`.
    pub options: Option<Vec<String>>,

    pub question: String,

    pub r#type: QuestionKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionQuestion {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>, r#type: impl Into<QuestionKind>) -> Self {
        Self {
            id: None,
            options: None,
            question: question.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `id`.
    #[must_use]
    pub fn id(mut self, id: impl Into<String>) -> Self {
        self.id = Some(id.into());
        self
    }

    /// Sets `options`.
    #[must_use]
    pub fn options(mut self, options: impl Into<Vec<String>>) -> Self {
        self.options = Some(options.into());
        self
    }
}

impl crate::models::codec::Decode for DecisionQuestion {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("id")?;
        let field_1 = fields.optional("options")?;
        let field_2 = fields.required("question")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            options: field_1,
            question: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionQuestion {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "id", &self.id)?;
        crate::models::codec::put_some(out, "options", &self.options)?;
        out.put("question", &self.question)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionQuestion {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionQuestion {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
