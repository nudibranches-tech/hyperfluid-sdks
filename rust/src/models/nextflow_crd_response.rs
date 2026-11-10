// this file is @generated
use super::{
    effective_volume_backend::EffectiveVolumeBackend,
    nextflow_crd_status_response::NextflowCrdStatusResponse,
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_scm_request::NextflowScmRequest, nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest,
};

/// The live `Nextflow` CRD spec (source of truth in K8s) plus the
/// operator-owned `status`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowCrdResponse {
    pub buckets: Vec<String>,

    /// Nextflow config text applied to every run; empty = none set.
    pub config: String,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub egress: Option<NextflowEgressRequest>,

    pub head: Option<NextflowHeadRequest>,

    pub runtime_image: Option<String>,

    pub scm: Option<NextflowScmRequest>,

    pub status: NextflowCrdStatusResponse,

    pub storage: Option<NextflowStorageRequest>,

    pub task_quota: Option<NextflowTaskQuotaRequest>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        buckets: Vec<String>,
        config: impl Into<String>,
        status: NextflowCrdStatusResponse,
    ) -> Self {
        Self {
            buckets,
            config: config.into(),
            effective_volume_backend: None,
            egress: None,
            head: None,
            runtime_image: None,
            scm: None,
            status,
            storage: None,
            task_quota: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowCrdResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("buckets")?;
        let field_1 = fields.required("config")?;
        let field_2 = fields.optional("effective_volume_backend")?;
        let field_3 = fields.optional("egress")?;
        let field_4 = fields.optional("head")?;
        let field_5 = fields.optional("runtime_image")?;
        let field_6 = fields.optional("scm")?;
        let field_7 = fields.required("status")?;
        let field_8 = fields.optional("storage")?;
        let field_9 = fields.optional("task_quota")?;
        let rest = fields.rest()?;
        Ok(Self {
            buckets: field_0,
            config: field_1,
            effective_volume_backend: field_2,
            egress: field_3,
            head: field_4,
            runtime_image: field_5,
            scm: field_6,
            status: field_7,
            storage: field_8,
            task_quota: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowCrdResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("buckets", &self.buckets)?;
        out.put("config", &self.config)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "head", &self.head)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "scm", &self.scm)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        crate::models::codec::put_some(out, "task_quota", &self.task_quota)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowCrdResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowCrdResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
