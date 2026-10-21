// this file is @generated
use serde::{Deserialize, Serialize};

use super::{chart_encodings::ChartEncodings, chart_options::ChartOptions, chart_type::ChartType};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct WidgetChart {
    pub chart_type: ChartType,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub encodings: Option<ChartEncodings>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub options: Option<ChartOptions>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidgetChart {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(chart_type: ChartType) -> Self {
        Self {
            chart_type,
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
