// this file is @generated
use super::metric_panel_dto::MetricPanelDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceMetricsResponse {
    /// End of the window read, unix seconds.
    pub end: i64,

    pub panels: Vec<MetricPanelDto>,

    /// The preset read (`1h`…), or `custom` for an explicit `from`/`to`.
    pub range: String,

    pub resource_id: String,

    pub resource_type: String,

    /// Start of the window read, unix seconds.
    pub start: i64,

    pub step_seconds: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceMetricsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        end: i64,
        panels: Vec<MetricPanelDto>,
        range: impl Into<String>,
        resource_id: impl Into<String>,
        resource_type: impl Into<String>,
        start: i64,
        step_seconds: i64,
    ) -> Self {
        Self {
            end,
            panels,
            range: range.into(),
            resource_id: resource_id.into(),
            resource_type: resource_type.into(),
            start,
            step_seconds,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceMetricsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("end")?;
        let field_1 = fields.required("panels")?;
        let field_2 = fields.required("range")?;
        let field_3 = fields.required("resource_id")?;
        let field_4 = fields.required("resource_type")?;
        let field_5 = fields.required("start")?;
        let field_6 = fields.required("step_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            end: field_0,
            panels: field_1,
            range: field_2,
            resource_id: field_3,
            resource_type: field_4,
            start: field_5,
            step_seconds: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceMetricsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("end", &self.end)?;
        out.put("panels", &self.panels)?;
        out.put("range", &self.range)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("resource_type", &self.resource_type)?;
        out.put("start", &self.start)?;
        out.put("step_seconds", &self.step_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceMetricsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceMetricsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
