// this file is @generated
use super::build_test_state::BuildTestState;

/// The test of a Build that proves an Example.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExampleTest {
    pub build_id: uuid::Uuid,

    pub commit_sha: String,

    pub name: String,

    pub ran_at: Option<chrono::DateTime<chrono::Utc>>,

    pub state: BuildTestState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExampleTest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        build_id: uuid::Uuid,
        commit_sha: impl Into<String>,
        name: impl Into<String>,
        state: impl Into<BuildTestState>,
    ) -> Self {
        Self {
            build_id,
            commit_sha: commit_sha.into(),
            name: name.into(),
            ran_at: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExampleTest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("build_id")?;
        let field_1 = fields.required("commit_sha")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("ran_at")?;
        let field_4 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            build_id: field_0,
            commit_sha: field_1,
            name: field_2,
            ran_at: field_3,
            state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExampleTest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("build_id", &self.build_id)?;
        out.put("commit_sha", &self.commit_sha)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "ran_at", &self.ran_at)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExampleTest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExampleTest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
