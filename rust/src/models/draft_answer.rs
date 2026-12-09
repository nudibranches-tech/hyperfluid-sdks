// this file is @generated

/// An answer to a question the Assistant asked, or (without `question`) something the person added.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftAnswer {
    pub answer: String,

    /// The question as it was asked; absent for something the person added on their own.
    pub question: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftAnswer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answer: impl Into<String>) -> Self {
        Self {
            answer: answer.into(),
            question: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `question`.
    #[must_use]
    pub fn question(mut self, question: impl Into<String>) -> Self {
        self.question = Some(Some(question.into()));
        self
    }

    /// Sends `question` as `null`, clearing it.
    #[must_use]
    pub fn clear_question(mut self) -> Self {
        self.question = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DraftAnswer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answer")?;
        let field_1 = fields.nullable("question")?;
        let rest = fields.rest()?;
        Ok(Self {
            answer: field_0,
            question: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftAnswer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answer", &self.answer)?;
        crate::models::codec::put_some(out, "question", &self.question)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftAnswer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftAnswer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
