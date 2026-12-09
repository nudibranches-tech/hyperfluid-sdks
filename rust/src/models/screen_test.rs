// this file is @generated
use super::build_test_state::BuildTestState;

/// The generated test of a screen-state in the Build (`test_s1_default`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScreenTest {
    pub build_id: uuid::Uuid,

    pub name: String,

    pub state: BuildTestState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScreenTest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        build_id: uuid::Uuid,
        name: impl Into<String>,
        state: impl Into<BuildTestState>,
    ) -> Self {
        Self {
            build_id,
            name: name.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScreenTest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build_id")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            name: field_1,
            state: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScreenTest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build_id", &self.build_id)?;
        out.put("name", &self.name)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScreenTest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScreenTest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
