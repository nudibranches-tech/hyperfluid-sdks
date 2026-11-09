// this file is @generated
use super::{metric_series_dto::MetricSeriesDto, panel_kind::PanelKind, unit::Unit};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MetricPanelDto {
    pub id: String,

    pub kind: PanelKind,

    pub series: Vec<MetricSeriesDto>,

    pub title: String,

    pub unit: Unit,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MetricPanelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<PanelKind>,
        series: Vec<MetricSeriesDto>,
        title: impl Into<String>,
        unit: impl Into<Unit>,
    ) -> Self {
        Self {
            id: id.into(),
            kind: kind.into(),
            series,
            title: title.into(),
            unit: unit.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MetricPanelDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("series")?;
        let field_3 = fields.required("title")?;
        let field_4 = fields.required("unit")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            series: field_2,
            title: field_3,
            unit: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MetricPanelDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("series", &self.series)?;
        out.put("title", &self.title)?;
        out.put("unit", &self.unit)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MetricPanelDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MetricPanelDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
