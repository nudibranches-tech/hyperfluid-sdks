// this file is @generated
use super::{
    run_limits_view::RunLimitsView, run_stage_entry::RunStageEntry,
    run_timeline_build::RunTimelineBuild, run_usage::RunUsage, ygg_run_status::YggRunStatus,
};

/// `GET …/runs/{id}/timeline`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunTimelineView {
    pub build: Option<RunTimelineBuild>,

    /// "Build it" (or the instruction): the run was queued.
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The latest moment anything happened in the run's session or a subagent's.
    pub last_activity_at: Option<chrono::DateTime<chrono::Utc>>,

    pub limits: Option<RunLimitsView>,

    /// When the Preview of the Change was up on that Build; absent while it is not.
    pub preview_ready_at: Option<chrono::DateTime<chrono::Utc>>,

    pub run_id: uuid::Uuid,

    /// Each change of status or stage, the oldest first.
    pub stages: Vec<RunStageEntry>,

    pub status: YggRunStatus,

    pub usage: RunUsage,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunTimelineView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        run_id: uuid::Uuid,
        stages: Vec<RunStageEntry>,
        status: impl Into<YggRunStatus>,
        usage: RunUsage,
    ) -> Self {
        Self {
            build: None,
            created_at,
            finished_at: None,
            last_activity_at: None,
            limits: None,
            preview_ready_at: None,
            run_id,
            stages,
            status: status.into(),
            usage,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunTimelineView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("build")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.optional("last_activity_at")?;
        let field_4 = fields.optional("limits")?;
        let field_5 = fields.optional("preview_ready_at")?;
        let field_6 = fields.required("run_id")?;
        let field_7 = fields.required("stages")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.required("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            build: field_0,
            created_at: field_1,
            finished_at: field_2,
            last_activity_at: field_3,
            limits: field_4,
            preview_ready_at: field_5,
            run_id: field_6,
            stages: field_7,
            status: field_8,
            usage: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunTimelineView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "build", &self.build)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        crate::models::codec::put_some(out, "last_activity_at", &self.last_activity_at)?;
        crate::models::codec::put_some(out, "limits", &self.limits)?;
        crate::models::codec::put_some(out, "preview_ready_at", &self.preview_ready_at)?;
        out.put("run_id", &self.run_id)?;
        out.put("stages", &self.stages)?;
        out.put("status", &self.status)?;
        out.put("usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunTimelineView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunTimelineView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
