// this file is @generated
use super::{chart_encodings::ChartEncodings, chart_options::ChartOptions, chart_type::ChartType};

#[derive(Clone, Debug, PartialEq)]
pub struct WidgetChart {
    pub chart_type: ChartType,

    pub encodings: Option<ChartEncodings>,

    pub options: Option<ChartOptions>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidgetChart {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(chart_type: impl Into<ChartType>) -> Self {
        Self {
            chart_type: chart_type.into(),
            encodings: None,
            options: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `encodings`.
    #[must_use]
    pub fn encodings(mut self, encodings: impl Into<ChartEncodings>) -> Self {
        self.encodings = Some(encodings.into());
        self
    }

    /// Sets `options`.
    #[must_use]
    pub fn options(mut self, options: impl Into<ChartOptions>) -> Self {
        self.options = Some(options.into());
        self
    }
}

impl crate::models::codec::Decode for WidgetChart {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("chart_type")?;
        let field_1 = fields.optional("encodings")?;
        let field_2 = fields.optional("options")?;
        let rest = fields.rest()?;
        Ok(Self {
            chart_type: field_0,
            encodings: field_1,
            options: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WidgetChart {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("chart_type", &self.chart_type)?;
        crate::models::codec::put_some(out, "encodings", &self.encodings)?;
        crate::models::codec::put_some(out, "options", &self.options)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WidgetChart {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WidgetChart {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
