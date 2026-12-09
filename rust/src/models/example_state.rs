// this file is @generated
use super::{
    check_state::CheckState, example_check::ExampleCheck, example_evidence::ExampleEvidence,
    example_test::ExampleTest,
};

/// What the runs say about one Example of a Spec version.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExampleState {
    pub check: Option<ExampleCheck>,

    pub evidence: ExampleEvidence,

    pub id: String,

    /// The release of Preview the run was made against.
    pub release: Option<i32>,

    pub state: CheckState,

    pub test: Option<ExampleTest>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExampleState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        evidence: impl Into<ExampleEvidence>,
        id: impl Into<String>,
        state: impl Into<CheckState>,
    ) -> Self {
        Self {
            check: None,
            evidence: evidence.into(),
            id: id.into(),
            release: None,
            state: state.into(),
            test: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExampleState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("check")?;
        let field_1 = fields.required("evidence")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.optional("release")?;
        let field_4 = fields.required("state")?;
        let field_5 = fields.optional("test")?;
        let rest = fields.rest()?;
        Ok(Self {
            check: field_0,
            evidence: field_1,
            id: field_2,
            release: field_3,
            state: field_4,
            test: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExampleState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "check", &self.check)?;
        out.put("evidence", &self.evidence)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "release", &self.release)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "test", &self.test)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExampleState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExampleState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
