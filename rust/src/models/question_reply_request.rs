// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct QuestionReplyRequest {
    /// User answers in the order of the request's questions. Each answer is
    /// the list of selected option labels (or one custom free-text answer);
    /// a single-select question sends a one-element list.
    pub answers: Vec<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QuestionReplyRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(answers: Vec<Vec<String>>) -> Self {
        Self {
            answers,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QuestionReplyRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answers")?;
        let rest = fields.rest()?;
        Ok(Self {
            answers: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QuestionReplyRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answers", &self.answers)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QuestionReplyRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QuestionReplyRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
