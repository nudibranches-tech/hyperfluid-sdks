// this file is @generated
use super::{
    drop_reason_count::DropReasonCount, traffic_point::TrafficPoint, traffic_scope::TrafficScope,
};

/// The traffic of one edge over a window.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EdgeTrafficResponse {
    /// `false` when the metrics store could not answer in time: nothing is
    /// known, which is not the same as no traffic.
    pub available: bool,

    pub drop_reasons: Vec<DropReasonCount>,

    /// Whether the store says why flows were dropped (it does for a pair, not
    /// for the flows to the world).
    pub drop_reasons_available: bool,

    pub dropped_per_sec: Vec<TrafficPoint>,

    pub dropped_total: Option<i64>,

    /// Forwarded flows a second, each point a rate over `max(step, 120 s)`.
    pub forwarded_per_sec: Vec<TrafficPoint>,

    /// Forwarded flows over the whole window.
    pub forwarded_total: Option<i64>,

    pub from: chrono::DateTime<chrono::Utc>,

    /// At least one series matched the selectors. `false` with `available`: the
    /// workload mapping missed, or nothing flowed.
    pub matched: bool,

    pub scope: TrafficScope,

    pub step_secs: i64,

    pub to: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EdgeTrafficResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        drop_reasons: Vec<DropReasonCount>,
        drop_reasons_available: bool,
        dropped_per_sec: Vec<TrafficPoint>,
        forwarded_per_sec: Vec<TrafficPoint>,
        from: chrono::DateTime<chrono::Utc>,
        matched: bool,
        scope: impl Into<TrafficScope>,
        step_secs: i64,
        to: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            available,
            drop_reasons,
            drop_reasons_available,
            dropped_per_sec,
            dropped_total: None,
            forwarded_per_sec,
            forwarded_total: None,
            from,
            matched,
            scope: scope.into(),
            step_secs,
            to,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EdgeTrafficResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("drop_reasons")?;
        let field_2 = fields.required("drop_reasons_available")?;
        let field_3 = fields.required("dropped_per_sec")?;
        let field_4 = fields.optional("dropped_total")?;
        let field_5 = fields.required("forwarded_per_sec")?;
        let field_6 = fields.optional("forwarded_total")?;
        let field_7 = fields.required("from")?;
        let field_8 = fields.required("matched")?;
        let field_9 = fields.required("scope")?;
        let field_10 = fields.required("step_secs")?;
        let field_11 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            drop_reasons: field_1,
            drop_reasons_available: field_2,
            dropped_per_sec: field_3,
            dropped_total: field_4,
            forwarded_per_sec: field_5,
            forwarded_total: field_6,
            from: field_7,
            matched: field_8,
            scope: field_9,
            step_secs: field_10,
            to: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EdgeTrafficResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("drop_reasons", &self.drop_reasons)?;
        out.put("drop_reasons_available", &self.drop_reasons_available)?;
        out.put("dropped_per_sec", &self.dropped_per_sec)?;
        crate::models::codec::put_some(out, "dropped_total", &self.dropped_total)?;
        out.put("forwarded_per_sec", &self.forwarded_per_sec)?;
        crate::models::codec::put_some(out, "forwarded_total", &self.forwarded_total)?;
        out.put("from", &self.from)?;
        out.put("matched", &self.matched)?;
        out.put("scope", &self.scope)?;
        out.put("step_secs", &self.step_secs)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EdgeTrafficResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EdgeTrafficResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
