// this file is @generated
use super::dashboard_widget::DashboardWidget;

#[derive(Clone, Debug, PartialEq)]
pub struct CopilotRepairContext {
    /// The execution error surfaced by Bifrost/Trino.
    pub error: String,

    pub widget: DashboardWidget,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopilotRepairContext {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(error: impl Into<String>, widget: DashboardWidget) -> Self {
        Self {
            error: error.into(),
            widget,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CopilotRepairContext {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("error")?;
        let field_1 = fields.required("widget")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            widget: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopilotRepairContext {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("error", &self.error)?;
        out.put("widget", &self.widget)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopilotRepairContext {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopilotRepairContext {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
