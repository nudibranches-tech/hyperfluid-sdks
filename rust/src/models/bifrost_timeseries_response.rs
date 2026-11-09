// this file is @generated
use super::{
    bifrost_timeseries_point_dto::BifrostTimeseriesPointDto, metrics_range::MetricsRange,
    timeseries_metric::TimeseriesMetric,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostTimeseriesResponse {
    pub end: i64,

    pub metric: TimeseriesMetric,

    pub points: Vec<BifrostTimeseriesPointDto>,

    pub range: MetricsRange,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTimeseriesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        metric: impl Into<TimeseriesMetric>,
        points: Vec<BifrostTimeseriesPointDto>,
        range: impl Into<MetricsRange>,
        start: i64,
    ) -> Self {
        Self {
            end,
            metric: metric.into(),
            points,
            range: range.into(),
            start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostTimeseriesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("metric")?;
        let field_2 = fields.required("points")?;
        let field_3 = fields.required("range")?;
        let field_4 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            metric: field_1,
            points: field_2,
            range: field_3,
            start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostTimeseriesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("metric", &self.metric)?;
        out.put("points", &self.points)?;
        out.put("range", &self.range)?;
        out.put("start", &self.start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostTimeseriesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostTimeseriesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
