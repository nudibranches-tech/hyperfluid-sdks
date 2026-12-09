// this file is @generated
use super::{
    build_status::BuildStatus, build_waiting::BuildWaiting, item_test_state::ItemTestState,
};

/// The Build of the commit a run pushed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionBuild {
    pub commit_sha: String,

    pub failed: i32,

    pub id: uuid::Uuid,

    /// The items the instruction wrote, each with what the tests say.
    pub items: Vec<ItemTestState>,

    pub passed: i32,

    pub skipped: i32,

    pub status: BuildStatus,

    pub waiting: Option<BuildWaiting>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionBuild {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        commit_sha: impl Into<String>,
        failed: i32,
        id: uuid::Uuid,
        items: Vec<ItemTestState>,
        passed: i32,
        skipped: i32,
        status: impl Into<BuildStatus>,
    ) -> Self {
        Self {
            commit_sha: commit_sha.into(),
            failed,
            id,
            items,
            passed,
            skipped,
            status: status.into(),
            waiting: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionBuild {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("commit_sha")?;
        let field_1 = fields.required("failed")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("items")?;
        let field_4 = fields.required("passed")?;
        let field_5 = fields.required("skipped")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.optional("waiting")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_sha: field_0,
            failed: field_1,
            id: field_2,
            items: field_3,
            passed: field_4,
            skipped: field_5,
            status: field_6,
            waiting: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionBuild {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("commit_sha", &self.commit_sha)?;
        out.put("failed", &self.failed)?;
        out.put("id", &self.id)?;
        out.put("items", &self.items)?;
        out.put("passed", &self.passed)?;
        out.put("skipped", &self.skipped)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "waiting", &self.waiting)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionBuild {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionBuild {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
