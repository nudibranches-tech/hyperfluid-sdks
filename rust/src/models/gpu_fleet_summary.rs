// this file is @generated

/// Fleet-wide GPU aggregates — always visible to any authenticated org member
/// (shared physical infra, ADR-0023 §5).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GpuFleetSummary {
    /// GPUs currently claimed by scheduled workloads (Σ per-node `allocated`).
    pub allocated: i32,

    /// GPUs free right now (Σ per-node `free`).
    pub free: i32,

    /// Number of GPU nodes in the fleet.
    pub node_count: i32,

    /// Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"),
    /// sorted, deduplicated.
    pub product_models: Vec<String>,

    /// Number of nodes currently schedulable (Ready & not cordoned/tainted).
    pub schedulable_count: i32,

    /// Total schedulable GPUs across the fleet (Σ per-node `allocatable`).
    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuFleetSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allocated: i32,
        free: i32,
        node_count: i32,
        product_models: Vec<String>,
        schedulable_count: i32,
        total: i32,
    ) -> Self {
        Self {
            allocated,
            free,
            node_count,
            product_models,
            schedulable_count,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GpuFleetSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allocated")?;
        let field_1 = fields.required("free")?;
        let field_2 = fields.required("node_count")?;
        let field_3 = fields.required("product_models")?;
        let field_4 = fields.required("schedulable_count")?;
        let field_5 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            allocated: field_0,
            free: field_1,
            node_count: field_2,
            product_models: field_3,
            schedulable_count: field_4,
            total: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GpuFleetSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allocated", &self.allocated)?;
        out.put("free", &self.free)?;
        out.put("node_count", &self.node_count)?;
        out.put("product_models", &self.product_models)?;
        out.put("schedulable_count", &self.schedulable_count)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GpuFleetSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GpuFleetSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
