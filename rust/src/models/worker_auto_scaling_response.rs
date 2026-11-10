// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkerAutoScalingResponse {
    pub enabled: bool,

    pub max_replicas: i32,

    pub min_replicas: i32,

    pub target_cpu_utilization: i32,

    pub target_memory_utilization: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkerAutoScalingResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        max_replicas: i32,
        min_replicas: i32,
        target_cpu_utilization: i32,
    ) -> Self {
        Self {
            enabled,
            max_replicas,
            min_replicas,
            target_cpu_utilization,
            target_memory_utilization: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkerAutoScalingResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("enabled")?;
        let field_1 = fields.required("max_replicas")?;
        let field_2 = fields.required("min_replicas")?;
        let field_3 = fields.required("target_cpu_utilization")?;
        let field_4 = fields.optional("target_memory_utilization")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            max_replicas: field_1,
            min_replicas: field_2,
            target_cpu_utilization: field_3,
            target_memory_utilization: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkerAutoScalingResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("enabled", &self.enabled)?;
        out.put("max_replicas", &self.max_replicas)?;
        out.put("min_replicas", &self.min_replicas)?;
        out.put("target_cpu_utilization", &self.target_cpu_utilization)?;
        crate::models::codec::put_some(
            out,
            "target_memory_utilization",
            &self.target_memory_utilization,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkerAutoScalingResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkerAutoScalingResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
