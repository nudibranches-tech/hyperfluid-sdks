// this file is @generated
use super::draft_spec::DraftSpec;

/// "Is the barcode scanner supported?", asked in the workshop.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftQuestionRequest {
    pub current: Option<Option<DraftSpec>>,

    /// Their question (at most 1000 characters).
    pub question: String,

    /// What the person needs, in their words (at most 4000 characters).
    pub sentence: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftQuestionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(question: impl Into<String>, sentence: impl Into<String>) -> Self {
        Self {
            current: None,
            question: question.into(),
            sentence: sentence.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `current`.
    #[must_use]
    pub fn current(mut self, current: impl Into<DraftSpec>) -> Self {
        self.current = Some(Some(current.into()));
        self
    }

    /// Sends `current` as `null`, clearing it.
    #[must_use]
    pub fn clear_current(mut self) -> Self {
        self.current = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DraftQuestionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("current")?;
        let field_1 = fields.required("question")?;
        let field_2 = fields.required("sentence")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            question: field_1,
            sentence: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftQuestionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "current", &self.current)?;
        out.put("question", &self.question)?;
        out.put("sentence", &self.sentence)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftQuestionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftQuestionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
