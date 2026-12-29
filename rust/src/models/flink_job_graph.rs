// this file is @generated
use super::{flink_job_graph_edge::FlinkJobGraphEdge, flink_job_graph_vertex::FlinkJobGraphVertex};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkJobGraph {
    pub edges: Vec<FlinkJobGraphEdge>,

    pub vertices: Vec<FlinkJobGraphVertex>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobGraph {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edges: Vec<FlinkJobGraphEdge>, vertices: Vec<FlinkJobGraphVertex>) -> Self {
        Self {
            edges,
            vertices,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkJobGraph {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("edges")?;
        let field_1 = fields.required("vertices")?;
        let rest = fields.rest()?;
        Ok(Self {
            edges: field_0,
            vertices: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobGraph {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("edges", &self.edges)?;
        out.put("vertices", &self.vertices)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobGraph {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobGraph {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
