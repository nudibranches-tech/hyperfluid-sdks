// this file is @generated
use super::flink_job_tasks_dto::FlinkJobTasksDto;

/// The deployment's current job: the live one, else the most recently changed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkJobResponse {
    pub duration_ms: Option<i64>,

    pub end_time: Option<chrono::DateTime<chrono::Utc>>,

    pub job_id: String,

    pub name: String,

    pub start_time: Option<chrono::DateTime<chrono::Utc>>,

    /// The Flink job status (`RUNNING`, `FAILED`, ...), or `UNKNOWN`.
    pub state: String,

    pub tasks: FlinkJobTasksDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        job_id: impl Into<String>,
        name: impl Into<String>,
        state: impl Into<String>,
        tasks: FlinkJobTasksDto,
    ) -> Self {
        Self {
            duration_ms: None,
            end_time: None,
            job_id: job_id.into(),
            name: name.into(),
            start_time: None,
            state: state.into(),
            tasks,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkJobResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("duration_ms")?;
        let field_1 = fields.optional("end_time")?;
        let field_2 = fields.required("job_id")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("start_time")?;
        let field_5 = fields.required("state")?;
        let field_6 = fields.required("tasks")?;
        let rest = fields.rest()?;
        Ok(Self {
            duration_ms: field_0,
            end_time: field_1,
            job_id: field_2,
            name: field_3,
            start_time: field_4,
            state: field_5,
            tasks: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "end_time", &self.end_time)?;
        out.put("job_id", &self.job_id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "start_time", &self.start_time)?;
        out.put("state", &self.state)?;
        out.put("tasks", &self.tasks)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
