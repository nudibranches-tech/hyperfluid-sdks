// this file is @generated
use super::{design_finding::DesignFinding, design_render::DesignRender, screen_test::ScreenTest};

/// A state of a Screen: how it is reached, its renders, its test and its findings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignState {
    /// The Role it is seen as.
    pub r#as: Option<String>,

    pub fail: Option<String>,

    pub findings: Vec<DesignFinding>,

    pub given: Option<String>,

    /// One per width the Screen renders at, widest first.
    pub renders: Vec<DesignRender>,

    pub state: String,

    pub test: Option<ScreenTest>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: Vec<DesignFinding>,
        renders: Vec<DesignRender>,
        state: impl Into<String>,
    ) -> Self {
        Self {
            r#as: None,
            fail: None,
            findings,
            given: None,
            renders,
            state: state.into(),
            test: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("as")?;
        let field_1 = fields.optional("fail")?;
        let field_2 = fields.required("findings")?;
        let field_3 = fields.optional("given")?;
        let field_4 = fields.required("renders")?;
        let field_5 = fields.required("state")?;
        let field_6 = fields.optional("test")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#as: field_0,
            fail: field_1,
            findings: field_2,
            given: field_3,
            renders: field_4,
            state: field_5,
            test: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "as", &self.r#as)?;
        crate::models::codec::put_some(out, "fail", &self.fail)?;
        out.put("findings", &self.findings)?;
        crate::models::codec::put_some(out, "given", &self.given)?;
        out.put("renders", &self.renders)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "test", &self.test)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
