// this file is @generated
use super::{
    build_status::BuildStatus, build_step::BuildStep, build_test::BuildTest,
    build_waiting::BuildWaiting, capture_summary::CaptureSummary,
};

/// A Build as stored and shown.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuildView {
    pub capture: Option<CaptureSummary>,

    pub change_id: Option<uuid::Uuid>,

    /// The commit built.
    pub commit_sha: String,

    /// Later heads that differ only under `openspec/**`, which this Build stands for.
    pub covered_shas: Vec<String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The image of each Part, by digest.
    pub digests: std::collections::HashMap<String, String>,

    /// The Part the Build failed at, when the failure is one Part's (`failed_step` is then stored
    /// as `image:<part>` / `tests:<part>`).
    pub failed_part: Option<String>,

    pub failed_step: Option<BuildStep>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    /// The end of the log, shown in plain words when the Build failed.
    pub log_tail: Option<String>,

    pub log_url: Option<String>,

    pub product_id: uuid::Uuid,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: BuildStatus,

    pub tests: Vec<BuildTest>,

    pub waiting: Option<BuildWaiting>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        commit_sha: impl Into<String>,
        covered_shas: Vec<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        digests: std::collections::HashMap<String, String>,
        id: uuid::Uuid,
        product_id: uuid::Uuid,
        status: impl Into<BuildStatus>,
        tests: Vec<BuildTest>,
    ) -> Self {
        Self {
            capture: None,
            change_id: None,
            commit_sha: commit_sha.into(),
            covered_shas,
            created_at,
            digests,
            failed_part: None,
            failed_step: None,
            finished_at: None,
            id,
            log_tail: None,
            log_url: None,
            product_id,
            started_at: None,
            status: status.into(),
            tests,
            waiting: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuildView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("capture")?;
        let field_1 = fields.optional("change_id")?;
        let field_2 = fields.required("commit_sha")?;
        let field_3 = fields.required("covered_shas")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.required("digests")?;
        let field_6 = fields.optional("failed_part")?;
        let field_7 = fields.optional("failed_step")?;
        let field_8 = fields.optional("finished_at")?;
        let field_9 = fields.required("id")?;
        let field_10 = fields.optional("log_tail")?;
        let field_11 = fields.optional("log_url")?;
        let field_12 = fields.required("product_id")?;
        let field_13 = fields.optional("started_at")?;
        let field_14 = fields.required("status")?;
        let field_15 = fields.required("tests")?;
        let field_16 = fields.optional("waiting")?;
        let rest = fields.rest()?;
        Ok(Self {
            capture: field_0,
            change_id: field_1,
            commit_sha: field_2,
            covered_shas: field_3,
            created_at: field_4,
            digests: field_5,
            failed_part: field_6,
            failed_step: field_7,
            finished_at: field_8,
            id: field_9,
            log_tail: field_10,
            log_url: field_11,
            product_id: field_12,
            started_at: field_13,
            status: field_14,
            tests: field_15,
            waiting: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "capture", &self.capture)?;
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        out.put("commit_sha", &self.commit_sha)?;
        out.put("covered_shas", &self.covered_shas)?;
        out.put("created_at", &self.created_at)?;
        out.put("digests", &self.digests)?;
        crate::models::codec::put_some(out, "failed_part", &self.failed_part)?;
        crate::models::codec::put_some(out, "failed_step", &self.failed_step)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "log_tail", &self.log_tail)?;
        crate::models::codec::put_some(out, "log_url", &self.log_url)?;
        out.put("product_id", &self.product_id)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        out.put("tests", &self.tests)?;
        crate::models::codec::put_some(out, "waiting", &self.waiting)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
