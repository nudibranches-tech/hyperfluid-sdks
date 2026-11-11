// this file is @generated
use super::noul_criteria::NoulCriteria;

#[derive(Clone, Debug, PartialEq)]
pub struct SystemOneQuestionNoulVariant {
    pub criteria: Option<NoulCriteria>,

    pub instructions: Option<serde_json::Value>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneQuestionNoulVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            criteria: None,
            instructions: None,
            r#type: "noul".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `criteria`.
    #[must_use]
    pub fn criteria(mut self, criteria: impl Into<NoulCriteria>) -> Self {
        self.criteria = Some(criteria.into());
        self
    }

    /// Sets `instructions`.
    #[must_use]
    pub fn instructions(mut self, instructions: impl Into<serde_json::Value>) -> Self {
        self.instructions = Some(instructions.into());
        self
    }
}

impl crate::models::codec::Decode for SystemOneQuestionNoulVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("criteria")?;
        let field_1 = fields.optional("instructions")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            criteria: field_0,
            instructions: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneQuestionNoulVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "criteria", &self.criteria)?;
        crate::models::codec::put_some(out, "instructions", &self.instructions)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneQuestionNoulVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneQuestionNoulVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `type` to `noul`.
impl Default for SystemOneQuestionNoulVariant {
    fn default() -> Self {
        Self {
            criteria: Default::default(),
            instructions: Default::default(),
            r#type: "noul".into(),
            extra: serde_json::Map::new(),
        }
    }
}
