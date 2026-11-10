// this file is @generated
use super::custom_metric_series_dto::CustomMetricSeriesDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomMetricsQueryResponse {
    pub end: i64,

    pub range: String,

    pub resource_id: String,

    pub series: Vec<CustomMetricSeriesDto>,

    pub start: i64,

    pub step_seconds: i64,

    /// `true` when more series matched than the cap and the rest were dropped:
    /// aggregate (`sum by (…)`) to see them all.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricsQueryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        range: impl Into<String>,
        resource_id: impl Into<String>,
        series: Vec<CustomMetricSeriesDto>,
        start: i64,
        step_seconds: i64,
        truncated: bool,
    ) -> Self {
        Self {
            end,
            range: range.into(),
            resource_id: resource_id.into(),
            series,
            start,
            step_seconds,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomMetricsQueryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("range")?;
        let field_2 = fields.required("resource_id")?;
        let field_3 = fields.required("series")?;
        let field_4 = fields.required("start")?;
        let field_5 = fields.required("step_seconds")?;
        let field_6 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            range: field_1,
            resource_id: field_2,
            series: field_3,
            start: field_4,
            step_seconds: field_5,
            truncated: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomMetricsQueryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("range", &self.range)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("series", &self.series)?;
        out.put("start", &self.start)?;
        out.put("step_seconds", &self.step_seconds)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomMetricsQueryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomMetricsQueryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
