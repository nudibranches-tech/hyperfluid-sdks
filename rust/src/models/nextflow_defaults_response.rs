// this file is @generated

/// Platform defaults an absent environment/run field resolves to at reconcile
/// (ADR-0050 §5) - read straight off `hf_lib_domain_nextflow`'s constants, so
/// this is the single source of truth the frontend's placeholders follow
/// instead of a hand-copied TypeScript duplicate that can drift.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NextflowDefaultsResponse {
    /// Default head CPU (request and limit).
    pub head_cpu: String,

    /// Default head memory (request and limit).
    pub head_memory: String,

    /// Ceiling on `spec.buckets`.
    pub max_buckets: i32,

    /// Largest accepted environment `config` text, in bytes.
    pub max_config_bytes: i32,

    /// Largest accepted `params` document, in bytes.
    pub max_params_bytes: i32,

    /// Longest accepted run name.
    pub max_run_name_len: i32,

    /// Nextflow release the platform runtime image is built on.
    pub nextflow_version: String,

    /// Default head wall-clock ceiling of a run, in minutes.
    pub run_timeout_minutes: i32,

    /// Default total CPU of the task namespace.
    pub task_cpu: String,

    /// Default `count/pods` ceiling of the task namespace.
    pub task_max_pods: i32,

    /// Default total memory of the task namespace.
    pub task_memory: String,

    /// Default size of the shared work volume (a Kubernetes quantity).
    pub work_volume_size: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NextflowDefaultsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        head_cpu: impl Into<String>,
        head_memory: impl Into<String>,
        max_buckets: i32,
        max_config_bytes: i32,
        max_params_bytes: i32,
        max_run_name_len: i32,
        nextflow_version: impl Into<String>,
        run_timeout_minutes: i32,
        task_cpu: impl Into<String>,
        task_max_pods: i32,
        task_memory: impl Into<String>,
        work_volume_size: impl Into<String>,
    ) -> Self {
        Self {
            head_cpu: head_cpu.into(),
            head_memory: head_memory.into(),
            max_buckets,
            max_config_bytes,
            max_params_bytes,
            max_run_name_len,
            nextflow_version: nextflow_version.into(),
            run_timeout_minutes,
            task_cpu: task_cpu.into(),
            task_max_pods,
            task_memory: task_memory.into(),
            work_volume_size: work_volume_size.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NextflowDefaultsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("head_cpu")?;
        let field_1 = fields.required("head_memory")?;
        let field_2 = fields.required("max_buckets")?;
        let field_3 = fields.required("max_config_bytes")?;
        let field_4 = fields.required("max_params_bytes")?;
        let field_5 = fields.required("max_run_name_len")?;
        let field_6 = fields.required("nextflow_version")?;
        let field_7 = fields.required("run_timeout_minutes")?;
        let field_8 = fields.required("task_cpu")?;
        let field_9 = fields.required("task_max_pods")?;
        let field_10 = fields.required("task_memory")?;
        let field_11 = fields.required("work_volume_size")?;
        let rest = fields.rest()?;
        Ok(Self {
            head_cpu: field_0,
            head_memory: field_1,
            max_buckets: field_2,
            max_config_bytes: field_3,
            max_params_bytes: field_4,
            max_run_name_len: field_5,
            nextflow_version: field_6,
            run_timeout_minutes: field_7,
            task_cpu: field_8,
            task_max_pods: field_9,
            task_memory: field_10,
            work_volume_size: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NextflowDefaultsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("head_cpu", &self.head_cpu)?;
        out.put("head_memory", &self.head_memory)?;
        out.put("max_buckets", &self.max_buckets)?;
        out.put("max_config_bytes", &self.max_config_bytes)?;
        out.put("max_params_bytes", &self.max_params_bytes)?;
        out.put("max_run_name_len", &self.max_run_name_len)?;
        out.put("nextflow_version", &self.nextflow_version)?;
        out.put("run_timeout_minutes", &self.run_timeout_minutes)?;
        out.put("task_cpu", &self.task_cpu)?;
        out.put("task_max_pods", &self.task_max_pods)?;
        out.put("task_memory", &self.task_memory)?;
        out.put("work_volume_size", &self.work_volume_size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NextflowDefaultsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NextflowDefaultsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
