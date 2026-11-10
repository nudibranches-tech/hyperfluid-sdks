// this file is @generated

/// What a flavor resolves to on the pod, as the operator renders it —
/// request = limit on each container, and the data-root PVC size.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunnerResourcesDto {
    pub dind_cpu: String,

    pub dind_memory: String,

    /// Docker data root (the Block-mode OCI store PVC).
    pub disk: String,

    pub runner_cpu: String,

    pub runner_memory: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunnerResourcesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        dind_cpu: impl Into<String>,
        dind_memory: impl Into<String>,
        disk: impl Into<String>,
        runner_cpu: impl Into<String>,
        runner_memory: impl Into<String>,
    ) -> Self {
        Self {
            dind_cpu: dind_cpu.into(),
            dind_memory: dind_memory.into(),
            disk: disk.into(),
            runner_cpu: runner_cpu.into(),
            runner_memory: runner_memory.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunnerResourcesDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dind_cpu")?;
        let field_1 = fields.required("dind_memory")?;
        let field_2 = fields.required("disk")?;
        let field_3 = fields.required("runner_cpu")?;
        let field_4 = fields.required("runner_memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            dind_cpu: field_0,
            dind_memory: field_1,
            disk: field_2,
            runner_cpu: field_3,
            runner_memory: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunnerResourcesDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dind_cpu", &self.dind_cpu)?;
        out.put("dind_memory", &self.dind_memory)?;
        out.put("disk", &self.disk)?;
        out.put("runner_cpu", &self.runner_cpu)?;
        out.put("runner_memory", &self.runner_memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunnerResourcesDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunnerResourcesDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
