// this file is @generated
use super::{decision_answer::DecisionAnswer, decision_usage::DecisionUsage};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DecisionResponse {
    /// One per question, in request order.
    pub answers: Vec<DecisionAnswer>,

    /// `dec-<uuid v4>` (the gateway request id).
    pub id: String,

    /// The name the caller addressed (flavor or model).
    pub model: String,

    /// Always `decision`.
    pub object: String,

    pub usage: DecisionUsage,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        answers: Vec<DecisionAnswer>,
        id: impl Into<String>,
        model: impl Into<String>,
        object: impl Into<String>,
        usage: DecisionUsage,
    ) -> Self {
        Self {
            answers,
            id: id.into(),
            model: model.into(),
            object: object.into(),
            usage,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DecisionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answers")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("model")?;
        let field_3 = fields.required("object")?;
        let field_4 = fields.required("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            answers: field_0,
            id: field_1,
            model: field_2,
            object: field_3,
            usage: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answers", &self.answers)?;
        out.put("id", &self.id)?;
        out.put("model", &self.model)?;
        out.put("object", &self.object)?;
        out.put("usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
