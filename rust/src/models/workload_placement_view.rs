// this file is @generated
use super::{
    workload_placement_group_ref::WorkloadPlacementGroupRef,
    workload_spread_view::WorkloadSpreadView,
};

/// The placement of a workload.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadPlacementView {
    pub current: WorkloadPlacementGroupRef,

    pub pending: Option<WorkloadPlacementGroupRef>,

    /// The organization may no longer aim at the current group (its grant
    /// was revoked, D4). The workload keeps running and healing; a new
    /// workload cannot be placed there.
    pub revoked: bool,

    pub spread: Option<WorkloadSpreadView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadPlacementView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(current: WorkloadPlacementGroupRef, revoked: bool) -> Self {
        Self {
            current,
            pending: None,
            revoked,
            spread: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadPlacementView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.optional("pending")?;
        let field_2 = fields.required("revoked")?;
        let field_3 = fields.optional("spread")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            pending: field_1,
            revoked: field_2,
            spread: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadPlacementView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        crate::models::codec::put_some(out, "pending", &self.pending)?;
        out.put("revoked", &self.revoked)?;
        crate::models::codec::put_some(out, "spread", &self.spread)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadPlacementView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadPlacementView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
