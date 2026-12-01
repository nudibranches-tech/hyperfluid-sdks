// this file is @generated
use super::{
    bifrost_timeseries_point_dto::BifrostTimeseriesPointDto, timeseries_metric::TimeseriesMetric,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostTimeseriesResponse {
    /// Seconds one point covers: each `ts` is the start of a bucket this long.
    pub bucket_seconds: i64,

    pub end: i64,

    pub metric: TimeseriesMetric,

    pub points: Vec<BifrostTimeseriesPointDto>,

    /// The preset read (`1h`…), or `custom` for an explicit `from`/`to`.
    pub range: String,

    pub start: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTimeseriesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_seconds: i64,
        end: i64,
        metric: impl Into<TimeseriesMetric>,
        points: Vec<BifrostTimeseriesPointDto>,
        range: impl Into<String>,
        start: i64,
    ) -> Self {
        Self {
            bucket_seconds,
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
        let field_0 = fields.required("bucket_seconds")?;
        let field_1 = fields.required("end")?;
        let field_2 = fields.required("metric")?;
        let field_3 = fields.required("points")?;
        let field_4 = fields.required("range")?;
        let field_5 = fields.required("start")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_seconds: field_0,
            end: field_1,
            metric: field_2,
            points: field_3,
            range: field_4,
            start: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostTimeseriesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_seconds", &self.bucket_seconds)?;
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
