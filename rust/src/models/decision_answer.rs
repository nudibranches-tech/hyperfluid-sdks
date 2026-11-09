// this file is @generated
use super::{option_probability::OptionProbability, question_kind::QuestionKind};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DecisionAnswer {
    pub id: Option<String>,

    pub index: i32,

    /// Top option for `choice`/`noul`; absent for `score`.
    pub label: Option<String>,

    /// Sums to 1 (±1e-9). `choice`: request order. `noul`/`score`: [yes, no].
    pub options: Vec<OptionProbability>,

    /// `score` only: P(yes) in [0,1].
    pub score: Option<f64>,

    pub r#type: QuestionKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionAnswer {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        index: i32,
        options: Vec<OptionProbability>,
        r#type: impl Into<QuestionKind>,
    ) -> Self {
        Self {
            id: None,
            index,
            label: None,
            options,
            score: None,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DecisionAnswer {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("id")?;
        let field_1 = fields.required("index")?;
        let field_2 = fields.optional("label")?;
        let field_3 = fields.required("options")?;
        let field_4 = fields.optional("score")?;
        let field_5 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            index: field_1,
            label: field_2,
            options: field_3,
            score: field_4,
            r#type: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionAnswer {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("index", &self.index)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        out.put("options", &self.options)?;
        crate::models::codec::put_some(out, "score", &self.score)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionAnswer {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionAnswer {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
