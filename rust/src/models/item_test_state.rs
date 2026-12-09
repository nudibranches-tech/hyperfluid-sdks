// this file is @generated
use super::build_test_state::BuildTestState;

/// What the tests of a Build say about one Spec item.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemTestState {
    /// `<node>/<kind>/<id>`.
    pub key: String,

    pub state: Option<BuildTestState>,

    /// The first test that says so.
    pub test: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemTestState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            state: None,
            test: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemTestState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.optional("state")?;
        let field_2 = fields.optional("test")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            state: field_1,
            test: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemTestState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::put_some(out, "test", &self.test)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemTestState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemTestState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
