// this file is @generated
use super::question_option::QuestionOption;

/// One question inside a pending question request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QuestionInfo {
    /// True when a free-text custom answer is allowed (opencode defaults to
    /// allowing it when the field is absent).
    pub custom: bool,

    /// Very short label (chip/tag) for the question.
    pub header: String,

    /// True when several options may be selected.
    pub multiple: bool,

    /// The available choices.
    pub options: Vec<QuestionOption>,

    /// The complete question to ask the user.
    pub question: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        custom: bool,
        header: impl Into<String>,
        multiple: bool,
        options: Vec<QuestionOption>,
        question: impl Into<String>,
    ) -> Self {
        Self {
            custom,
            header: header.into(),
            multiple,
            options,
            question: question.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuestionInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("custom")?;
        let field_1 = fields.required("header")?;
        let field_2 = fields.required("multiple")?;
        let field_3 = fields.required("options")?;
        let field_4 = fields.required("question")?;
        let rest = fields.rest()?;
        Ok(Self {
            custom: field_0,
            header: field_1,
            multiple: field_2,
            options: field_3,
            question: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuestionInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("custom", &self.custom)?;
        out.put("header", &self.header)?;
        out.put("multiple", &self.multiple)?;
        out.put("options", &self.options)?;
        out.put("question", &self.question)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuestionInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuestionInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
