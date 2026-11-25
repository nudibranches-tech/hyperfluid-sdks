// this file is @generated
use super::collector_state::CollectorState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CollectorStatus {
    pub last_success_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Events the relay reported lost in the last pass: the counts are a floor.
    pub lost_events: i64,

    /// Edges the last pass could not keep because it reached its bound.
    pub refused_edges: i64,

    pub state: CollectorState,

    /// Seconds at the start of the last pass's window that a node's Hubble
    /// ring buffer had already overwritten: traffic of those seconds on that
    /// node is missing. Any of these three above 0 means the map may be
    /// incomplete.
    pub uncovered_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CollectorStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        lost_events: i64,
        refused_edges: i64,
        state: impl Into<CollectorState>,
        uncovered_secs: i64,
    ) -> Self {
        Self {
            last_success_at: None,
            lost_events,
            refused_edges,
            state: state.into(),
            uncovered_secs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CollectorStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("last_success_at")?;
        let field_1 = fields.required("lost_events")?;
        let field_2 = fields.required("refused_edges")?;
        let field_3 = fields.required("state")?;
        let field_4 = fields.required("uncovered_secs")?;
        let rest = fields.rest()?;
        Ok(Self {
            last_success_at: field_0,
            lost_events: field_1,
            refused_edges: field_2,
            state: field_3,
            uncovered_secs: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CollectorStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "last_success_at", &self.last_success_at)?;
        out.put("lost_events", &self.lost_events)?;
        out.put("refused_edges", &self.refused_edges)?;
        out.put("state", &self.state)?;
        out.put("uncovered_secs", &self.uncovered_secs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CollectorStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CollectorStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
