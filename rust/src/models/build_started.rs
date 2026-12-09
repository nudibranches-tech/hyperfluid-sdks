// this file is @generated
use super::{build_view::BuildView, run_view::RunView};

/// What a press of Build started: a run of the Builder, or, when no AI Task is left to run, the
/// Build of the head.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct BuildStarted {
    pub build: Option<BuildView>,

    pub run: Option<RunView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildStarted {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            build: None,
            run: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildStarted {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.optional("run")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            run: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildStarted {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        crate::models::codec::put_some(out, "run", &self.run)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildStarted {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildStarted {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
