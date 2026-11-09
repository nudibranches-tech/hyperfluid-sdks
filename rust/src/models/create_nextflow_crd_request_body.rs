// this file is @generated
use super::{
    nextflow_egress_request::NextflowEgressRequest, nextflow_head_request::NextflowHeadRequest,
    nextflow_scm_request::NextflowScmRequest, nextflow_storage_request::NextflowStorageRequest,
    nextflow_task_quota_request::NextflowTaskQuotaRequest,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateNextflowCrdRequestBody {
    /// Harbor buckets the head may read and write (ADR-0050 §6).
    pub buckets: Option<Vec<String>>,

    /// Nextflow configuration applied to every run of the environment.
    /// Capped at `validation::MAX_CONFIG_BYTES`.
    pub config: Option<String>,

    /// Optional description (DB-only, not stored in the CRD).
    pub description: Option<Option<String>>,

    pub egress: Option<Option<NextflowEgressRequest>>,

    pub head: Option<Option<NextflowHeadRequest>>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only;
    /// cannot start or end with a hyphen. Also the environment's CR name, so
    /// it must compose into a task namespace under 63 characters.
    pub name: String,

    /// Override the platform Nextflow runtime image. When omitted, the
    /// operator-default image is used. Replaces the platform image wholesale,
    /// including its launch wrapper and plugin allowlist.
    pub runtime_image: Option<Option<String>>,

    pub scm: Option<Option<NextflowScmRequest>>,

    pub storage: Option<Option<NextflowStorageRequest>>,

    /// User-defined tags (DB-only, not stored in the CRD). At most 20, each
    /// at most 64 characters.
    pub tags: Option<Vec<String>>,

    pub task_quota: Option<Option<NextflowTaskQuotaRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateNextflowCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            buckets: None,
            config: None,
            description: None,
            egress: None,
            head: None,
            name: name.into(),
            runtime_image: None,
            scm: None,
            storage: None,
            tags: None,
            task_quota: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `buckets`.
    #[must_use]
    pub fn buckets(mut self, buckets: impl Into<Vec<String>>) -> Self {
        self.buckets = Some(buckets.into());
        self
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<String>) -> Self {
        self.config = Some(config.into());
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<NextflowEgressRequest>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `head`.
    #[must_use]
    pub fn head(mut self, head: impl Into<NextflowHeadRequest>) -> Self {
        self.head = Some(Some(head.into()));
        self
    }

    /// Sends `head` as `null`, clearing it.
    #[must_use]
    pub fn clear_head(mut self) -> Self {
        self.head = Some(None);
        self
    }

    /// Sets `runtime_image`.
    #[must_use]
    pub fn runtime_image(mut self, runtime_image: impl Into<String>) -> Self {
        self.runtime_image = Some(Some(runtime_image.into()));
        self
    }

    /// Sends `runtime_image` as `null`, clearing it.
    #[must_use]
    pub fn clear_runtime_image(mut self) -> Self {
        self.runtime_image = Some(None);
        self
    }

    /// Sets `scm`.
    #[must_use]
    pub fn scm(mut self, scm: impl Into<NextflowScmRequest>) -> Self {
        self.scm = Some(Some(scm.into()));
        self
    }

    /// Sends `scm` as `null`, clearing it.
    #[must_use]
    pub fn clear_scm(mut self) -> Self {
        self.scm = Some(None);
        self
    }

    /// Sets `storage`.
    #[must_use]
    pub fn storage(mut self, storage: impl Into<NextflowStorageRequest>) -> Self {
        self.storage = Some(Some(storage.into()));
        self
    }

    /// Sends `storage` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage(mut self) -> Self {
        self.storage = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `task_quota`.
    #[must_use]
    pub fn task_quota(mut self, task_quota: impl Into<NextflowTaskQuotaRequest>) -> Self {
        self.task_quota = Some(Some(task_quota.into()));
        self
    }

    /// Sends `task_quota` as `null`, clearing it.
    #[must_use]
    pub fn clear_task_quota(mut self) -> Self {
        self.task_quota = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateNextflowCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("buckets")?;
        let field_1 = fields.optional("config")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.nullable("egress")?;
        let field_4 = fields.nullable("head")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.nullable("runtime_image")?;
        let field_7 = fields.nullable("scm")?;
        let field_8 = fields.nullable("storage")?;
        let field_9 = fields.optional("tags")?;
        let field_10 = fields.nullable("task_quota")?;
        let rest = fields.rest()?;
        Ok(Self {
            buckets: field_0,
            config: field_1,
            description: field_2,
            egress: field_3,
            head: field_4,
            name: field_5,
            runtime_image: field_6,
            scm: field_7,
            storage: field_8,
            tags: field_9,
            task_quota: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateNextflowCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "buckets", &self.buckets)?;
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "head", &self.head)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "runtime_image", &self.runtime_image)?;
        crate::models::codec::put_some(out, "scm", &self.scm)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "task_quota", &self.task_quota)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateNextflowCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateNextflowCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
