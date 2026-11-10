// this file is @generated
use super::widget_chart::WidgetChart;

/// A widget proposal: everything but id/layout, which the client assigns when
/// the user pins it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CopilotWidgetProposal {
    pub chart: WidgetChart,

    pub data_dock_id: uuid::Uuid,

    pub sql: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotWidgetProposal {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        chart: WidgetChart,
        data_dock_id: uuid::Uuid,
        sql: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            chart,
            data_dock_id,
            sql: sql.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CopilotWidgetProposal {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("chart")?;
        let field_1 = fields.required("data_dock_id")?;
        let field_2 = fields.required("sql")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            chart: field_0,
            data_dock_id: field_1,
            sql: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopilotWidgetProposal {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("chart", &self.chart)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        out.put("sql", &self.sql)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopilotWidgetProposal {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopilotWidgetProposal {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
