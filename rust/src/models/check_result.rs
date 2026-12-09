// this file is @generated
use super::{check_step::CheckStep, outcome::Outcome};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CheckResult {
    pub detail: Option<String>,

    pub example: String,

    pub outcome: Outcome,

    /// The step (from 1) that did not pass.
    pub step: Option<i32>,

    /// Every step that ran, in order, with its request and answer; empty on a run recorded before
    /// steps were kept, or on a check that could not start.
    pub steps: Option<Vec<CheckStep>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(example: impl Into<String>, outcome: impl Into<Outcome>) -> Self {
        Self {
            detail: None,
            example: example.into(),
            outcome: outcome.into(),
            step: None,
            steps: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CheckResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("detail")?;
        let field_1 = fields.required("example")?;
        let field_2 = fields.required("outcome")?;
        let field_3 = fields.optional("step")?;
        let field_4 = fields.optional("steps")?;
        let rest = fields.rest()?;
        Ok(Self {
            detail: field_0,
            example: field_1,
            outcome: field_2,
            step: field_3,
            steps: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("example", &self.example)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "step", &self.step)?;
        crate::models::codec::put_some(out, "steps", &self.steps)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
