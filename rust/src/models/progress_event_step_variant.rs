// this file is @generated
use super::progress_step::ProgressStep;

/// A step begins: the steps before it are done.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProgressEventStepVariant {
    pub step: ProgressStep,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProgressEventStepVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(step: impl Into<ProgressStep>) -> Self {
        Self {
            step: step.into(),
            r#type: "step".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProgressEventStepVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("step")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            step: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProgressEventStepVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("step", &self.step)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProgressEventStepVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProgressEventStepVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
