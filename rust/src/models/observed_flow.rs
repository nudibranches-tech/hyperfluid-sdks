// this file is @generated
use super::{flow_direction::FlowDirection, flow_verdict::FlowVerdict};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObservedFlow {
    pub count: i64,

    /// `true` when this flow matches a `ServiceLink` pair or is intra-
    /// namespace traffic — i.e. it was expected, not just observed.
    pub declared: bool,

    pub direction: FlowDirection,

    pub peer_namespace: String,

    pub peer_workload: String,

    pub verdict: FlowVerdict,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObservedFlow {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        declared: bool,
        direction: impl Into<FlowDirection>,
        peer_namespace: impl Into<String>,
        peer_workload: impl Into<String>,
        verdict: impl Into<FlowVerdict>,
    ) -> Self {
        Self {
            count,
            declared,
            direction: direction.into(),
            peer_namespace: peer_namespace.into(),
            peer_workload: peer_workload.into(),
            verdict: verdict.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObservedFlow {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("declared")?;
        let field_2 = fields.required("direction")?;
        let field_3 = fields.required("peer_namespace")?;
        let field_4 = fields.required("peer_workload")?;
        let field_5 = fields.required("verdict")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            declared: field_1,
            direction: field_2,
            peer_namespace: field_3,
            peer_workload: field_4,
            verdict: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObservedFlow {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("declared", &self.declared)?;
        out.put("direction", &self.direction)?;
        out.put("peer_namespace", &self.peer_namespace)?;
        out.put("peer_workload", &self.peer_workload)?;
        out.put("verdict", &self.verdict)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObservedFlow {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObservedFlow {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
