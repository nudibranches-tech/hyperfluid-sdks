// this file is @generated

/// A compute partition: a set of nodes and its Slurm partition.
#[derive(Clone, Debug, PartialEq)]
pub struct PartitionInput {
    /// CPU per compute node (e.g. `"2"`).
    pub cpu: Option<String>,

    /// Whether this is the cluster's default partition.
    pub default: Option<bool>,

    /// GPUs per compute node. Omit for CPU-only partitions.
    pub gpu: Option<Option<i32>>,

    /// Memory per compute node (e.g. `"4Gi"`).
    pub memory: Option<String>,

    /// Partition name (DNS-1123 label, unique within the dock).
    pub name: String,

    /// Maximum compute nodes (also the partition `MaxNodes` cap).
    pub node_max: Option<i32>,

    /// Minimum running compute nodes (`0` = scale-to-zero).
    pub node_min: Option<i32>,

    /// Maximum wall-clock time for a job (Slurm `MaxTime`, e.g. `"04:00:00"`).
    pub walltime_max: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PartitionInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            cpu: None,
            default: None,
            gpu: None,
            memory: None,
            name: name.into(),
            node_max: None,
            node_min: None,
            walltime_max: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cpu`.
    #[must_use]
    pub fn cpu(mut self, cpu: impl Into<String>) -> Self {
        self.cpu = Some(cpu.into());
        self
    }

    /// Sets `default`.
    #[must_use]
    pub fn default(mut self, default: impl Into<bool>) -> Self {
        self.default = Some(default.into());
        self
    }

    /// Sets `gpu`.
    #[must_use]
    pub fn gpu(mut self, gpu: impl Into<i32>) -> Self {
        self.gpu = Some(Some(gpu.into()));
        self
    }

    /// Sends `gpu` as `null`, clearing it.
    #[must_use]
    pub fn clear_gpu(mut self) -> Self {
        self.gpu = Some(None);
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(memory.into());
        self
    }

    /// Sets `node_max`.
    #[must_use]
    pub fn node_max(mut self, node_max: impl Into<i32>) -> Self {
        self.node_max = Some(node_max.into());
        self
    }

    /// Sets `node_min`.
    #[must_use]
    pub fn node_min(mut self, node_min: impl Into<i32>) -> Self {
        self.node_min = Some(node_min.into());
        self
    }

    /// Sets `walltime_max`.
    #[must_use]
    pub fn walltime_max(mut self, walltime_max: impl Into<String>) -> Self {
        self.walltime_max = Some(Some(walltime_max.into()));
        self
    }

    /// Sends `walltime_max` as `null`, clearing it.
    #[must_use]
    pub fn clear_walltime_max(mut self) -> Self {
        self.walltime_max = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PartitionInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu")?;
        let field_1 = fields.optional("default")?;
        let field_2 = fields.nullable("gpu")?;
        let field_3 = fields.optional("memory")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("node_max")?;
        let field_6 = fields.optional("node_min")?;
        let field_7 = fields.nullable("walltime_max")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            default: field_1,
            gpu: field_2,
            memory: field_3,
            name: field_4,
            node_max: field_5,
            node_min: field_6,
            walltime_max: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PartitionInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "default", &self.default)?;
        crate::models::codec::put_some(out, "gpu", &self.gpu)?;
        crate::models::codec::put_some(out, "memory", &self.memory)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "node_max", &self.node_max)?;
        crate::models::codec::put_some(out, "node_min", &self.node_min)?;
        crate::models::codec::put_some(out, "walltime_max", &self.walltime_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PartitionInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PartitionInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
