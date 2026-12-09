// this file is @generated
use super::{
    instruction_build::InstructionBuild, instruction_file::InstructionFile, run_error::RunError,
    ygg_run_status::YggRunStatus,
};

/// The run an instruction started, as its reply shows it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InstructionRun {
    pub build: Option<InstructionBuild>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub error: Option<RunError>,

    /// The files it changed; absent when not known (no push yet, or the forge did not say).
    pub files: Option<Vec<InstructionFile>>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub head_after: Option<String>,

    pub head_before: Option<String>,

    pub id: uuid::Uuid,

    pub nothing_to_change: bool,

    /// Its number in the Change, the first run being 1: "Run 3".
    pub number: i32,

    pub status: YggRunStatus,

    /// What the Builder says it did, and the assumptions it made.
    pub summary: Option<String>,

    /// The Tasks it carries, by key (`t1`); absent when it carries none the current Plan names.
    pub tasks: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InstructionRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        nothing_to_change: bool,
        number: i32,
        status: impl Into<YggRunStatus>,
    ) -> Self {
        Self {
            build: None,
            created_at,
            error: None,
            files: None,
            finished_at: None,
            head_after: None,
            head_before: None,
            id,
            nothing_to_change,
            number,
            status: status.into(),
            summary: None,
            tasks: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InstructionRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("error")?;
        let field_3 = fields.optional("files")?;
        let field_4 = fields.optional("finished_at")?;
        let field_5 = fields.optional("head_after")?;
        let field_6 = fields.optional("head_before")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("nothing_to_change")?;
        let field_9 = fields.required("number")?;
        let field_10 = fields.required("status")?;
        let field_11 = fields.optional("summary")?;
        let field_12 = fields.optional("tasks")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            created_at: field_1,
            error: field_2,
            files: field_3,
            finished_at: field_4,
            head_after: field_5,
            head_before: field_6,
            id: field_7,
            nothing_to_change: field_8,
            number: field_9,
            status: field_10,
            summary: field_11,
            tasks: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InstructionRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "files", &self.files)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        crate::models::codec::put_some(out, "head_after", &self.head_after)?;
        crate::models::codec::put_some(out, "head_before", &self.head_before)?;
        out.put("id", &self.id)?;
        out.put("nothing_to_change", &self.nothing_to_change)?;
        out.put("number", &self.number)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "summary", &self.summary)?;
        crate::models::codec::put_some(out, "tasks", &self.tasks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InstructionRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InstructionRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
