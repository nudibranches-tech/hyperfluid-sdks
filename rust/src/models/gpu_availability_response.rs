// this file is @generated

/// What the deploy surface needs to decide whether to offer the form at all,
/// and how big a GPU count it may offer (#3710).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GpuAvailabilityResponse {
    /// Effective `max_gpus` for the org; `-1` = unlimited.
    pub budget: i64,

    /// `budget - held`, floored at 0; `-1` when unlimited.
    pub budget_remaining: i64,

    /// `model_serving_enabled` for this org (deployment flag AND entitlement).
    /// `false` → the surface explains custom models are not enabled here.
    pub entitled: bool,

    /// Allocatable GPUs across the whole fleet, cordoned nodes included.
    pub fleet_allocatable: i32,

    /// Free GPUs on SCHEDULABLE cluster nodes.
    pub fleet_free: i32,

    /// Allocatable GPUs on schedulable nodes — the denominator behind
    /// "0 of 4 available".
    pub fleet_schedulable_allocatable: i32,

    /// GPUs the org currently holds across every workload kind.
    pub held: i64,

    /// The largest GPU count that could be satisfied right now:
    /// `min(budget_remaining, fleet_free)`. The dialog must never offer more.
    pub max_grantable: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuAvailabilityResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        budget: i64,
        budget_remaining: i64,
        entitled: bool,
        fleet_allocatable: i32,
        fleet_free: i32,
        fleet_schedulable_allocatable: i32,
        held: i64,
        max_grantable: i32,
    ) -> Self {
        Self {
            budget,
            budget_remaining,
            entitled,
            fleet_allocatable,
            fleet_free,
            fleet_schedulable_allocatable,
            held,
            max_grantable,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GpuAvailabilityResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("budget")?;
        let field_1 = fields.required("budget_remaining")?;
        let field_2 = fields.required("entitled")?;
        let field_3 = fields.required("fleet_allocatable")?;
        let field_4 = fields.required("fleet_free")?;
        let field_5 = fields.required("fleet_schedulable_allocatable")?;
        let field_6 = fields.required("held")?;
        let field_7 = fields.required("max_grantable")?;
        let rest = fields.rest()?;
        Ok(Self {
            budget: field_0,
            budget_remaining: field_1,
            entitled: field_2,
            fleet_allocatable: field_3,
            fleet_free: field_4,
            fleet_schedulable_allocatable: field_5,
            held: field_6,
            max_grantable: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GpuAvailabilityResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("budget", &self.budget)?;
        out.put("budget_remaining", &self.budget_remaining)?;
        out.put("entitled", &self.entitled)?;
        out.put("fleet_allocatable", &self.fleet_allocatable)?;
        out.put("fleet_free", &self.fleet_free)?;
        out.put(
            "fleet_schedulable_allocatable",
            &self.fleet_schedulable_allocatable,
        )?;
        out.put("held", &self.held)?;
        out.put("max_grantable", &self.max_grantable)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GpuAvailabilityResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GpuAvailabilityResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
