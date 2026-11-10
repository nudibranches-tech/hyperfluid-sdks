// this file is @generated
use super::metric_point_dto::MetricPointDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MetricSeriesDto {
    pub label: String,

    pub points: Vec<MetricPointDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetricSeriesDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(label: impl Into<String>, points: Vec<MetricPointDto>) -> Self {
        Self {
            label: label.into(),
            points,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MetricSeriesDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("label")?;
        let field_1 = fields.required("points")?;
        let rest = fields.rest()?;
        Ok(Self {
            label: field_0,
            points: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MetricSeriesDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("label", &self.label)?;
        out.put("points", &self.points)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MetricSeriesDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MetricSeriesDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
