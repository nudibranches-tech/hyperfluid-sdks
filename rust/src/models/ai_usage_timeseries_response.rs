// this file is @generated
use super::{ai_usage_series::AiUsageSeries, usage_source::UsageSource};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiUsageTimeseriesResponse {
    pub series: Vec<AiUsageSeries>,

    pub source: UsageSource,

    pub step_seconds: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiUsageTimeseriesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        series: Vec<AiUsageSeries>,
        source: impl Into<UsageSource>,
        step_seconds: i64,
    ) -> Self {
        Self {
            series,
            source: source.into(),
            step_seconds,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiUsageTimeseriesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("series")?;
        let field_1 = fields.required("source")?;
        let field_2 = fields.required("step_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            series: field_0,
            source: field_1,
            step_seconds: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiUsageTimeseriesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("series", &self.series)?;
        out.put("source", &self.source)?;
        out.put("step_seconds", &self.step_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiUsageTimeseriesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiUsageTimeseriesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
