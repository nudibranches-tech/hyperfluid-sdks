// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockCrdPartition {
    pub cpu: String,

    pub default: bool,

    pub gpu: Option<i32>,

    pub memory: String,

    pub name: String,

    pub node_max: i32,

    pub node_min: i32,

    pub walltime_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockCrdPartition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        default: bool,
        memory: impl Into<String>,
        name: impl Into<String>,
        node_max: i32,
        node_min: i32,
    ) -> Self {
        Self {
            cpu: cpu.into(),
            default,
            gpu: None,
            memory: memory.into(),
            name: name.into(),
            node_max,
            node_min,
            walltime_max: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ComputeDockCrdPartition {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu")?;
        let field_1 = fields.required("default")?;
        let field_2 = fields.optional("gpu")?;
        let field_3 = fields.required("memory")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("node_max")?;
        let field_6 = fields.required("node_min")?;
        let field_7 = fields.optional("walltime_max")?;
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

impl crate::models::codec::Encode for ComputeDockCrdPartition {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu", &self.cpu)?;
        out.put("default", &self.default)?;
        crate::models::codec::put_some(out, "gpu", &self.gpu)?;
        out.put("memory", &self.memory)?;
        out.put("name", &self.name)?;
        out.put("node_max", &self.node_max)?;
        out.put("node_min", &self.node_min)?;
        crate::models::codec::put_some(out, "walltime_max", &self.walltime_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ComputeDockCrdPartition {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ComputeDockCrdPartition {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
