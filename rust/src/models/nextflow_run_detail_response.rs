// this file is @generated

/// A run's DB row plus the fields only the CR carries: the spec's
/// pipeline-execution parameters (never mirrored to the DB) and the status
/// fields the operator writes as the head progresses (read straight off the
/// CR here for the freshest value, ahead of the internal API's next call).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowRunDetailResponse {
    /// Delete intermediate work files on success (CR-only).
    pub cleanup: Option<bool>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub exit_code: Option<i32>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    /// Head Job name.
    pub head_job: Option<String>,

    pub id: uuid::Uuid,

    /// Root of the resume chain: the run whose launch directory this run uses.
    pub launch_root: Option<String>,

    pub launched_by: Option<String>,

    pub message: Option<String>,

    pub name: String,

    pub nextflow_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// Pipeline parameters as a JSON object (CR-only, not mirrored to the DB).
    pub params: Option<String>,

    pub pipeline: String,

    pub profiles: Vec<String>,

    pub resume_from: Option<String>,

    pub revision: Option<String>,

    pub session_id: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: String,

    /// Wall-clock ceiling of the head, in minutes (CR-only).
    pub timeout_minutes: Option<i32>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunDetailResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        nextflow_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        pipeline: impl Into<String>,
        profiles: Vec<String>,
        status: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            cleanup: None,
            created_at,
            exit_code: None,
            finished_at: None,
            harbor_id,
            head_job: None,
            id,
            launch_root: None,
            launched_by: None,
            message: None,
            name: name.into(),
            nextflow_id,
            organization_id,
            params: None,
            pipeline: pipeline.into(),
            profiles,
            resume_from: None,
            revision: None,
            session_id: None,
            started_at: None,
            status: status.into(),
            timeout_minutes: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowRunDetailResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cleanup")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("exit_code")?;
        let field_3 = fields.optional("finished_at")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.optional("head_job")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("launch_root")?;
        let field_8 = fields.optional("launched_by")?;
        let field_9 = fields.optional("message")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("nextflow_id")?;
        let field_12 = fields.required("organization_id")?;
        let field_13 = fields.optional("params")?;
        let field_14 = fields.required("pipeline")?;
        let field_15 = fields.required("profiles")?;
        let field_16 = fields.optional("resume_from")?;
        let field_17 = fields.optional("revision")?;
        let field_18 = fields.optional("session_id")?;
        let field_19 = fields.optional("started_at")?;
        let field_20 = fields.required("status")?;
        let field_21 = fields.optional("timeout_minutes")?;
        let field_22 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            cleanup: field_0,
            created_at: field_1,
            exit_code: field_2,
            finished_at: field_3,
            harbor_id: field_4,
            head_job: field_5,
            id: field_6,
            launch_root: field_7,
            launched_by: field_8,
            message: field_9,
            name: field_10,
            nextflow_id: field_11,
            organization_id: field_12,
            params: field_13,
            pipeline: field_14,
            profiles: field_15,
            resume_from: field_16,
            revision: field_17,
            session_id: field_18,
            started_at: field_19,
            status: field_20,
            timeout_minutes: field_21,
            updated_at: field_22,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowRunDetailResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cleanup", &self.cleanup)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "head_job", &self.head_job)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "launch_root", &self.launch_root)?;
        crate::models::codec::put_some(out, "launched_by", &self.launched_by)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("nextflow_id", &self.nextflow_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "params", &self.params)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("profiles", &self.profiles)?;
        crate::models::codec::put_some(out, "resume_from", &self.resume_from)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "timeout_minutes", &self.timeout_minutes)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowRunDetailResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowRunDetailResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
