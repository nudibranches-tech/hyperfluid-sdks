// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PatchComputeDockCrdResponse {
    /// Partition names this patch dropped from `spec.slurm.partitions` that
    /// are STILL RUNNING nodes (and still billing): a `partitions` full
    /// replace only stops the operator from referencing a name going
    /// forward, it does not delete the NodeSet. The operator prunes the
    /// orphaned NodeSet on its own reconcile schedule; a name here stops
    /// appearing once that teardown lands (a subsequent `GET` also drops it
    /// from the live `partitions` status). Always empty when this patch left
    /// `partitions` untouched.
    pub orphaned_partitions: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchComputeDockCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(orphaned_partitions: Vec<String>) -> Self {
        Self {
            orphaned_partitions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PatchComputeDockCrdResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("orphaned_partitions")?;
        let rest = fields.rest()?;
        Ok(Self {
            orphaned_partitions: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchComputeDockCrdResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("orphaned_partitions", &self.orphaned_partitions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchComputeDockCrdResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchComputeDockCrdResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
