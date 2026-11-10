// this file is @generated
use super::{kpi_threshold::KpiThreshold, value_format::ValueFormat};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct ChartOptions {
    pub format: Option<ValueFormat>,

    /// Show the legend (default true when there is more than one series).
    pub legend: Option<bool>,

    /// Stack the y series instead of grouping them.
    pub stacked: Option<bool>,

    /// Target line drawn on cartesian charts (issue #2959).
    pub target: Option<f64>,

    /// Markdown body for a `text` widget (issue #2959).
    pub text: Option<String>,

    /// KPI thresholds for a `stat` widget, ascending by `at` (issue #2959).
    pub thresholds: Option<Vec<KpiThreshold>>,

    /// Unit suffix rendered next to values (e.g. "€", "ms", "%").
    pub unit: Option<String>,

    /// Treat the x column as time (temporal axis formatting).
    pub x_is_time: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChartOptions {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            format: None,
            legend: None,
            stacked: None,
            target: None,
            text: None,
            thresholds: None,
            unit: None,
            x_is_time: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `format`.
    #[must_use]
    pub fn format(mut self, format: impl Into<ValueFormat>) -> Self {
        self.format = Some(format.into());
        self
    }

    /// Sets `legend`.
    #[must_use]
    pub fn legend(mut self, legend: impl Into<bool>) -> Self {
        self.legend = Some(legend.into());
        self
    }

    /// Sets `stacked`.
    #[must_use]
    pub fn stacked(mut self, stacked: impl Into<bool>) -> Self {
        self.stacked = Some(stacked.into());
        self
    }

    /// Sets `target`.
    #[must_use]
    pub fn target(mut self, target: impl Into<f64>) -> Self {
        self.target = Some(target.into());
        self
    }

    /// Sets `text`.
    #[must_use]
    pub fn text(mut self, text: impl Into<String>) -> Self {
        self.text = Some(text.into());
        self
    }

    /// Sets `thresholds`.
    #[must_use]
    pub fn thresholds(mut self, thresholds: impl Into<Vec<KpiThreshold>>) -> Self {
        self.thresholds = Some(thresholds.into());
        self
    }

    /// Sets `unit`.
    #[must_use]
    pub fn unit(mut self, unit: impl Into<String>) -> Self {
        self.unit = Some(unit.into());
        self
    }

    /// Sets `x_is_time`.
    #[must_use]
    pub fn x_is_time(mut self, x_is_time: impl Into<bool>) -> Self {
        self.x_is_time = Some(x_is_time.into());
        self
    }
}

impl crate::models::codec::Decode for ChartOptions {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("format")?;
        let field_1 = fields.optional("legend")?;
        let field_2 = fields.optional("stacked")?;
        let field_3 = fields.optional("target")?;
        let field_4 = fields.optional("text")?;
        let field_5 = fields.optional("thresholds")?;
        let field_6 = fields.optional("unit")?;
        let field_7 = fields.optional("x_is_time")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            legend: field_1,
            stacked: field_2,
            target: field_3,
            text: field_4,
            thresholds: field_5,
            unit: field_6,
            x_is_time: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChartOptions {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "format", &self.format)?;
        crate::models::codec::put_some(out, "legend", &self.legend)?;
        crate::models::codec::put_some(out, "stacked", &self.stacked)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        crate::models::codec::put_some(out, "text", &self.text)?;
        crate::models::codec::put_some(out, "thresholds", &self.thresholds)?;
        crate::models::codec::put_some(out, "unit", &self.unit)?;
        crate::models::codec::put_some(out, "x_is_time", &self.x_is_time)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChartOptions {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChartOptions {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
