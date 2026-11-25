// this file is @generated
use super::{
    declared_by::DeclaredBy, edge_cut::EdgeCut, network_direction::NetworkDirection,
    network_protocol::NetworkProtocol, network_verdict::NetworkVerdict,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkEdge {
    pub cut: Option<EdgeCut>,

    /// The edge can be cut: a declaration allows it and nothing cuts it yet.
    /// Whether the caller may do it is decided when they try.
    pub cuttable: bool,

    pub declared_by: Option<DeclaredBy>,

    /// A [`NetworkNode::id`].
    pub destination: String,

    pub direction: NetworkDirection,

    /// For traffic entering a resource that has a public endpoint: the
    /// hostname or address it is reached at from outside.
    pub entry_point: Option<String>,

    pub first_seen: chrono::DateTime<chrono::Utc>,

    /// Flow events folded into this edge since it was first seen.
    pub flow_count: i64,

    pub id: uuid::Uuid,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    /// The destination port; `None` for ICMP.
    pub port: Option<i32>,

    pub protocol: NetworkProtocol,

    /// A [`NetworkNode::id`].
    pub source: String,

    pub verdict: NetworkVerdict,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NetworkEdge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cuttable: bool,
        destination: impl Into<String>,
        direction: impl Into<NetworkDirection>,
        first_seen: chrono::DateTime<chrono::Utc>,
        flow_count: i64,
        id: uuid::Uuid,
        last_seen: chrono::DateTime<chrono::Utc>,
        protocol: impl Into<NetworkProtocol>,
        source: impl Into<String>,
        verdict: impl Into<NetworkVerdict>,
    ) -> Self {
        Self {
            cut: None,
            cuttable,
            declared_by: None,
            destination: destination.into(),
            direction: direction.into(),
            entry_point: None,
            first_seen,
            flow_count,
            id,
            last_seen,
            port: None,
            protocol: protocol.into(),
            source: source.into(),
            verdict: verdict.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NetworkEdge {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cut")?;
        let field_1 = fields.required("cuttable")?;
        let field_2 = fields.optional("declared_by")?;
        let field_3 = fields.required("destination")?;
        let field_4 = fields.required("direction")?;
        let field_5 = fields.optional("entry_point")?;
        let field_6 = fields.required("first_seen")?;
        let field_7 = fields.required("flow_count")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("last_seen")?;
        let field_10 = fields.optional("port")?;
        let field_11 = fields.required("protocol")?;
        let field_12 = fields.required("source")?;
        let field_13 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            cut: field_0,
            cuttable: field_1,
            declared_by: field_2,
            destination: field_3,
            direction: field_4,
            entry_point: field_5,
            first_seen: field_6,
            flow_count: field_7,
            id: field_8,
            last_seen: field_9,
            port: field_10,
            protocol: field_11,
            source: field_12,
            verdict: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NetworkEdge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cut", &self.cut)?;
        out.put("cuttable", &self.cuttable)?;
        crate::models::codec::put_some(out, "declared_by", &self.declared_by)?;
        out.put("destination", &self.destination)?;
        out.put("direction", &self.direction)?;
        crate::models::codec::put_some(out, "entry_point", &self.entry_point)?;
        out.put("first_seen", &self.first_seen)?;
        out.put("flow_count", &self.flow_count)?;
        out.put("id", &self.id)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("protocol", &self.protocol)?;
        out.put("source", &self.source)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NetworkEdge {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NetworkEdge {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
