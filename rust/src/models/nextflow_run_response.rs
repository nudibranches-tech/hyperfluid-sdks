// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowRunResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub exit_code: Option<i32>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub launched_by: Option<String>,

    pub message: Option<String>,

    pub name: String,

    pub nextflow_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub pipeline: String,

    pub profiles: Vec<String>,

    pub resume_from: Option<String>,

    pub revision: Option<String>,

    pub session_id: Option<String>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowRunResponse {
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
            created_at,
            exit_code: None,
            finished_at: None,
            harbor_id,
            id,
            launched_by: None,
            message: None,
            name: name.into(),
            nextflow_id,
            organization_id,
            pipeline: pipeline.into(),
            profiles,
            resume_from: None,
            revision: None,
            session_id: None,
            started_at: None,
            status: status.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowRunResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("exit_code")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("launched_by")?;
        let field_6 = fields.optional("message")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("nextflow_id")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("pipeline")?;
        let field_11 = fields.required("profiles")?;
        let field_12 = fields.optional("resume_from")?;
        let field_13 = fields.optional("revision")?;
        let field_14 = fields.optional("session_id")?;
        let field_15 = fields.optional("started_at")?;
        let field_16 = fields.required("status")?;
        let field_17 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            exit_code: field_1,
            finished_at: field_2,
            harbor_id: field_3,
            id: field_4,
            launched_by: field_5,
            message: field_6,
            name: field_7,
            nextflow_id: field_8,
            organization_id: field_9,
            pipeline: field_10,
            profiles: field_11,
            resume_from: field_12,
            revision: field_13,
            session_id: field_14,
            started_at: field_15,
            status: field_16,
            updated_at: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowRunResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "exit_code", &self.exit_code)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "launched_by", &self.launched_by)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("nextflow_id", &self.nextflow_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("profiles", &self.profiles)?;
        crate::models::codec::put_some(out, "resume_from", &self.resume_from)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::put_some(out, "session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowRunResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowRunResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
