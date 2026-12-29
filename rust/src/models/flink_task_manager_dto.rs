// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct FlinkTaskManagerDto {
    pub cpu: String,

    pub memory: String,

    pub replicas: Option<i32>,

    pub task_slots: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkTaskManagerDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cpu: impl Into<String>, memory: impl Into<String>) -> Self {
        Self {
            cpu: cpu.into(),
            memory: memory.into(),
            replicas: None,
            task_slots: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(replicas.into());
        self
    }

    /// Sets `task_slots`.
    #[must_use]
    pub fn task_slots(mut self, task_slots: impl Into<i32>) -> Self {
        self.task_slots = Some(task_slots.into());
        self
    }
}

impl crate::models::codec::Decode for FlinkTaskManagerDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu")?;
        let field_1 = fields.required("memory")?;
        let field_2 = fields.optional("replicas")?;
        let field_3 = fields.optional("task_slots")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            memory: field_1,
            replicas: field_2,
            task_slots: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkTaskManagerDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu", &self.cpu)?;
        out.put("memory", &self.memory)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "task_slots", &self.task_slots)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkTaskManagerDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkTaskManagerDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
