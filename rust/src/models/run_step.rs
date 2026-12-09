// this file is @generated
use super::run_step_state::RunStepState;

/// One line of the agent's own todo list.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunStep {
    pub state: RunStepState,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<RunStepState>, title: impl Into<String>) -> Self {
        Self {
            state: state.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("state")?;
        let field_1 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            state: field_0,
            title: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("state", &self.state)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
