// this file is @generated
use super::{
    collector_status::CollectorStatus, network_edge::NetworkEdge, network_node::NetworkNode,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkMapResponse {
    pub collector: CollectorStatus,

    pub edges: Vec<NetworkEdge>,

    pub nodes: Vec<NetworkNode>,

    /// Edges last seen at or after this instant.
    pub since: chrono::DateTime<chrono::Utc>,

    /// More edges matched than the response carries; narrow the filters.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NetworkMapResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        collector: CollectorStatus,
        edges: Vec<NetworkEdge>,
        nodes: Vec<NetworkNode>,
        since: chrono::DateTime<chrono::Utc>,
        truncated: bool,
    ) -> Self {
        Self {
            collector,
            edges,
            nodes,
            since,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NetworkMapResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("collector")?;
        let field_1 = fields.required("edges")?;
        let field_2 = fields.required("nodes")?;
        let field_3 = fields.required("since")?;
        let field_4 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            collector: field_0,
            edges: field_1,
            nodes: field_2,
            since: field_3,
            truncated: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NetworkMapResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("collector", &self.collector)?;
        out.put("edges", &self.edges)?;
        out.put("nodes", &self.nodes)?;
        out.put("since", &self.since)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NetworkMapResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NetworkMapResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
