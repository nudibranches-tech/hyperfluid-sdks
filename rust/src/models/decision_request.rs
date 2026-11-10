// this file is @generated
use super::decision_question::DecisionQuestion;

#[derive(Clone, Debug, PartialEq)]
pub struct DecisionRequest {
    /// Org-scoped surface only; ignored on per-model routes.
    pub model: Option<Option<String>>,

    pub questions: Vec<DecisionQuestion>,

    pub state: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(questions: Vec<DecisionQuestion>, state: impl Into<String>) -> Self {
        Self {
            model: None,
            questions,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model`.
    #[must_use]
    pub fn model(mut self, model: impl Into<String>) -> Self {
        self.model = Some(Some(model.into()));
        self
    }

    /// Sends `model` as `null`, clearing it.
    #[must_use]
    pub fn clear_model(mut self) -> Self {
        self.model = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DecisionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("model")?;
        let field_1 = fields.required("questions")?;
        let field_2 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            questions: field_1,
            state: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "model", &self.model)?;
        out.put("questions", &self.questions)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
