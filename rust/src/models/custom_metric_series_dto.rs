// this file is @generated
use super::metric_point_dto::MetricPointDto;

/// One series of a custom-metrics query: a panel series (`label` + `points`)
/// plus the labels the store returned, for the legend.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomMetricSeriesDto {
    /// Legend text, without the platform's own scope labels.
    pub label: String,

    /// Every label of the series (`__name__` included when present).
    pub labels: std::collections::HashMap<String, String>,

    pub points: Vec<MetricPointDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricSeriesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        label: impl Into<String>,
        labels: std::collections::HashMap<String, String>,
        points: Vec<MetricPointDto>,
    ) -> Self {
        Self {
            label: label.into(),
            labels,
            points,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomMetricSeriesDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("label")?;
        let field_1 = fields.required("labels")?;
        let field_2 = fields.required("points")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            labels: field_1,
            points: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomMetricSeriesDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("label", &self.label)?;
        out.put("labels", &self.labels)?;
        out.put("points", &self.points)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomMetricSeriesDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomMetricSeriesDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
