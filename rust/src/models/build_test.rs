// this file is @generated
use super::build_test_state::BuildTestState;

/// One test the `test` command ran. `item_keys` are the Spec items its name binds it to
/// (`test_e9_…` proves the Example `e9`, `test_r5_…` the Rule `r5`), resolved through the Spec
/// at the built commit when the Build is read.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuildTest {
    /// How long it ran, when the report says (`--durations`).
    pub duration_ms: Option<i64>,

    pub item_keys: Option<Vec<String>>,

    /// The line (from 1) of the Build's kept log that reports it.
    pub log_line: Option<i32>,

    pub name: String,

    /// What the report printed about it (the traceback and assertion of a failure), cut to
    /// [`TEST_OUTPUT_MAX`].
    pub output: Option<String>,

    pub state: BuildTestState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildTest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, state: impl Into<BuildTestState>) -> Self {
        Self {
            duration_ms: None,
            item_keys: None,
            log_line: None,
            name: name.into(),
            output: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildTest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("duration_ms")?;
        let field_1 = fields.optional("item_keys")?;
        let field_2 = fields.optional("log_line")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("output")?;
        let field_5 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            duration_ms: field_0,
            item_keys: field_1,
            log_line: field_2,
            name: field_3,
            output: field_4,
            state: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildTest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "item_keys", &self.item_keys)?;
        crate::models::codec::put_some(out, "log_line", &self.log_line)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "output", &self.output)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildTest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildTest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
