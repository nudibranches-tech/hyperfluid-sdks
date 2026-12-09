// this file is @generated
use super::{check_step::CheckStep, outcome::Outcome};

/// The Staging check of an Example.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExampleCheck {
    pub detail: Option<String>,

    pub outcome: Outcome,

    pub ran_at: chrono::DateTime<chrono::Utc>,

    pub ran_by: uuid::Uuid,

    /// The release the check ran against.
    pub release: i32,

    /// The step (from 1) that did not pass.
    pub step: Option<i32>,

    /// Every step that ran, with its request and answer; absent on a run recorded before steps
    /// were kept.
    pub steps: Option<Vec<CheckStep>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExampleCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        outcome: impl Into<Outcome>,
        ran_at: chrono::DateTime<chrono::Utc>,
        ran_by: uuid::Uuid,
        release: i32,
    ) -> Self {
        Self {
            detail: None,
            outcome: outcome.into(),
            ran_at,
            ran_by,
            release,
            step: None,
            steps: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExampleCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("detail")?;
        let field_1 = fields.required("outcome")?;
        let field_2 = fields.required("ran_at")?;
        let field_3 = fields.required("ran_by")?;
        let field_4 = fields.required("release")?;
        let field_5 = fields.optional("step")?;
        let field_6 = fields.optional("steps")?;
        let rest = fields.rest()?;
        Ok(Self {
            detail: field_0,
            outcome: field_1,
            ran_at: field_2,
            ran_by: field_3,
            release: field_4,
            step: field_5,
            steps: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExampleCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        out.put("outcome", &self.outcome)?;
        out.put("ran_at", &self.ran_at)?;
        out.put("ran_by", &self.ran_by)?;
        out.put("release", &self.release)?;
        crate::models::codec::put_some(out, "step", &self.step)?;
        crate::models::codec::put_some(out, "steps", &self.steps)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExampleCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExampleCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
