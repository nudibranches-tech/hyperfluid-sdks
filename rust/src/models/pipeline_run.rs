// this file is @generated
use super::pipeline_run_status::PipelineRunStatus;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineRun {
    pub average_step_duration_millis: i64,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub failures: i64,

    pub files_processed: i64,

    pub files_scanned: i64,

    /// The run still says `Running` but stopped sending heartbeats long enough
    /// ago that the console has given its in-flight references to someone
    /// else.
    ///
    /// Nothing ever flips such a row to a terminal status — a pod killed
    /// outright simply stops beating — so without this a dead run is
    /// indistinguishable from a working one. Computed on read, so it is true
    /// of rows written long before this field existed. Always `false` for a
    /// run that is not `Running`.
    ///
    /// Optional on the wire: a client built from this spec must still be able
    /// to read a console that predates the field, which is the normal state
    /// during a rolling deploy, or whenever someone's CLI is newer than their
    /// cluster. Absent means "no opinion", which reads the same as `false`.
    pub heartbeat_lost: Option<bool>,

    pub id: uuid::Uuid,

    pub last_heartbeat_at: chrono::DateTime<chrono::Utc>,

    pub organization_id: uuid::Uuid,

    pub pipeline_id: uuid::Uuid,

    /// Name of the pod that executed the run, reported by the executor via the
    /// downward API. Scopes the run's log query to that pod's collected stream
    /// (ADR-0020); `None` falls back to the console-written stream.
    pub pod_name: Option<String>,

    pub run_duration_millis: i64,

    pub status: PipelineRunStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        average_step_duration_millis: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        failures: i64,
        files_processed: i64,
        files_scanned: i64,
        id: uuid::Uuid,
        last_heartbeat_at: chrono::DateTime<chrono::Utc>,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        run_duration_millis: i64,
        status: impl Into<PipelineRunStatus>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            average_step_duration_millis,
            created_at,
            failures,
            files_processed,
            files_scanned,
            heartbeat_lost: None,
            id,
            last_heartbeat_at,
            organization_id,
            pipeline_id,
            pod_name: None,
            run_duration_millis,
            status: status.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("average_step_duration_millis")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("failures")?;
        let field_3 = fields.required("files_processed")?;
        let field_4 = fields.required("files_scanned")?;
        let field_5 = fields.optional("heartbeat_lost")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("last_heartbeat_at")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("pipeline_id")?;
        let field_10 = fields.optional("pod_name")?;
        let field_11 = fields.required("run_duration_millis")?;
        let field_12 = fields.required("status")?;
        let field_13 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            average_step_duration_millis: field_0,
            created_at: field_1,
            failures: field_2,
            files_processed: field_3,
            files_scanned: field_4,
            heartbeat_lost: field_5,
            id: field_6,
            last_heartbeat_at: field_7,
            organization_id: field_8,
            pipeline_id: field_9,
            pod_name: field_10,
            run_duration_millis: field_11,
            status: field_12,
            updated_at: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put(
            "average_step_duration_millis",
            &self.average_step_duration_millis,
        )?;
        out.put("created_at", &self.created_at)?;
        out.put("failures", &self.failures)?;
        out.put("files_processed", &self.files_processed)?;
        out.put("files_scanned", &self.files_scanned)?;
        crate::models::codec::put_some(out, "heartbeat_lost", &self.heartbeat_lost)?;
        out.put("id", &self.id)?;
        out.put("last_heartbeat_at", &self.last_heartbeat_at)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("pipeline_id", &self.pipeline_id)?;
        crate::models::codec::put_some(out, "pod_name", &self.pod_name)?;
        out.put("run_duration_millis", &self.run_duration_millis)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
