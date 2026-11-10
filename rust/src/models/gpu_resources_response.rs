// this file is @generated
use super::{gpu_fleet_summary::GpuFleetSummary, gpu_node_view::GpuNodeView};

/// Cluster GPU inventory + allocation for the AI Gateway Resources tab.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GpuResourcesResponse {
    /// Per-node inventory + allocation, one entry per `GpuNode` CR.
    pub nodes: Vec<GpuNodeView>,

    pub summary: GpuFleetSummary,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuResourcesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(nodes: Vec<GpuNodeView>, summary: GpuFleetSummary) -> Self {
        Self {
            nodes,
            summary,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GpuResourcesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("nodes")?;
        let field_1 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            nodes: field_0,
            summary: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GpuResourcesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("nodes", &self.nodes)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GpuResourcesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GpuResourcesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
