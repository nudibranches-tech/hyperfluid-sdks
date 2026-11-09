// this file is @generated

/// Live node counts for one partition, mirrored from the CRD status by the
/// operator. Deliberately typed rather than passed through as raw JSON: this is
/// the only per-partition readiness signal the console and `hfctl` have.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ComputeDockPartitionStatus {
    /// Partition name, matching the dock's CRD spec.
    pub name: String,

    /// Compute nodes currently `Ready`.
    ///
    /// The alias is load-bearing: the operator serialises the CRD's
    /// `PartitionStatus` into the jsonb column, and that type is camelCase. No
    /// `serde(default)` on purpose — a shape this can no longer read must
    /// surface as "no counts yet", never as a confident `0`.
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
