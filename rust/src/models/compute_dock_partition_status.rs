// this file is @generated

/// Live node counts for one partition.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockPartitionStatus {
    /// Partition name, as in the compute dock's spec.
    pub name: String,

    /// Compute nodes currently `Ready`.
    pub ready_nodes: i32,

    /// Desired replicas for this partition.
    pub total_nodes: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ComputeDockPartitionStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, ready_nodes: i32, total_nodes: i32) -> Self {
        Self {
            name: name.into(),
            ready_nodes,
            total_nodes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ComputeDockPartitionStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("ready_nodes")?;
        let field_2 = fields.required("total_nodes")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            ready_nodes: field_1,
            total_nodes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ComputeDockPartitionStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("ready_nodes", &self.ready_nodes)?;
        out.put("total_nodes", &self.total_nodes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ComputeDockPartitionStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ComputeDockPartitionStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
