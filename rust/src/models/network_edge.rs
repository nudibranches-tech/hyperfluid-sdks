// this file is @generated
use super::{
    declared_by::DeclaredBy, edge_class::EdgeClass, edge_cut::EdgeCut, edge_link::EdgeLink,
    network_direction::NetworkDirection, network_protocol::NetworkProtocol,
    network_verdict::NetworkVerdict,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkEdge {
    /// `flow_count` over the edge's life, in seconds (at least 60). Hubble flow
    /// events, not connections: the weight of a line, never a rate "now".
    pub avg_flows_per_sec: Option<f64>,

    pub class: Option<EdgeClass>,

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

    /// Observed, and last seen more than 15 minutes before the collector's last
    /// success. `false` when the collector has no success yet: a stale
    /// collector never turns lines idle. A missing value means `false`.
    pub idle: Option<bool>,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    pub link: Option<EdgeLink>,

    /// `false`: a declared link no observed edge matches (only with
    /// `include_declared`). A missing value means `true`.
    pub observed: Option<bool>,

    /// `class == platform` only: whether the platform component's role explains
    /// this flow. `None` for the other classes.
    pub platform_expected: Option<bool>,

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
            avg_flows_per_sec: None,
            class: None,
            cut: None,
            cuttable,
            declared_by: None,
            destination: destination.into(),
            direction: direction.into(),
            entry_point: None,
            first_seen,
            flow_count,
            id,
            idle: None,
            last_seen,
            link: None,
            observed: None,
            platform_expected: None,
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
        let field_0 = fields.optional("avg_flows_per_sec")?;
        let field_1 = fields.optional("class")?;
        let field_2 = fields.optional("cut")?;
        let field_3 = fields.required("cuttable")?;
        let field_4 = fields.optional("declared_by")?;
        let field_5 = fields.required("destination")?;
        let field_6 = fields.required("direction")?;
        let field_7 = fields.optional("entry_point")?;
        let field_8 = fields.required("first_seen")?;
        let field_9 = fields.required("flow_count")?;
        let field_10 = fields.required("id")?;
        let field_11 = fields.optional("idle")?;
        let field_12 = fields.required("last_seen")?;
        let field_13 = fields.optional("link")?;
        let field_14 = fields.optional("observed")?;
        let field_15 = fields.optional("platform_expected")?;
        let field_16 = fields.optional("port")?;
        let field_17 = fields.required("protocol")?;
        let field_18 = fields.required("source")?;
        let field_19 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            avg_flows_per_sec: field_0,
            class: field_1,
            cut: field_2,
            cuttable: field_3,
            declared_by: field_4,
            destination: field_5,
            direction: field_6,
            entry_point: field_7,
            first_seen: field_8,
            flow_count: field_9,
            id: field_10,
            idle: field_11,
            last_seen: field_12,
            link: field_13,
            observed: field_14,
            platform_expected: field_15,
            port: field_16,
            protocol: field_17,
            source: field_18,
            verdict: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NetworkEdge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "avg_flows_per_sec", &self.avg_flows_per_sec)?;
        crate::models::codec::put_some(out, "class", &self.class)?;
        crate::models::codec::put_some(out, "cut", &self.cut)?;
        out.put("cuttable", &self.cuttable)?;
        crate::models::codec::put_some(out, "declared_by", &self.declared_by)?;
        out.put("destination", &self.destination)?;
        out.put("direction", &self.direction)?;
        crate::models::codec::put_some(out, "entry_point", &self.entry_point)?;
        out.put("first_seen", &self.first_seen)?;
        out.put("flow_count", &self.flow_count)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "idle", &self.idle)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "link", &self.link)?;
        crate::models::codec::put_some(out, "observed", &self.observed)?;
        crate::models::codec::put_some(out, "platform_expected", &self.platform_expected)?;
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
