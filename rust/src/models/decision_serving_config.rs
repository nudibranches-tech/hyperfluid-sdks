// this file is @generated
use super::{decision_runner::DecisionRunner, decision_surface::DecisionSurface};

/// Decision-specific serving options. Every field is an explicit override:
/// absent means "the platform resolves it at reconcile".
#[derive(Clone, Debug, Default, PartialEq)]
pub struct DecisionServingConfig {
    pub runner: Option<DecisionRunner>,

    /// Pins the surfaces this serving exposes (e.g. `[chat-logprobs]` for a
    /// guard model); absent means derived from the runtime and runner.
    pub surfaces: Option<Vec<DecisionSurface>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecisionServingConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            runner: None,
            surfaces: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `runner`.
    #[must_use]
    pub fn runner(mut self, runner: impl Into<DecisionRunner>) -> Self {
        self.runner = Some(runner.into());
        self
    }

    /// Sets `surfaces`.
    #[must_use]
    pub fn surfaces(mut self, surfaces: impl Into<Vec<DecisionSurface>>) -> Self {
        self.surfaces = Some(surfaces.into());
        self
    }
}

impl crate::models::codec::Decode for DecisionServingConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("runner")?;
        let field_1 = fields.optional("surfaces")?;
        let rest = fields.rest()?;
        Ok(Self {
            runner: field_0,
            surfaces: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecisionServingConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "runner", &self.runner)?;
        crate::models::codec::put_some(out, "surfaces", &self.surfaces)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecisionServingConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecisionServingConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
