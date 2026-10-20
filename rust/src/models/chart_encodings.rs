// this file is @generated
use serde::{Deserialize, Serialize};

/// Maps result-set columns to visual channels. Which fields matter depends on
/// the chart type (`stat` reads `value`, `pie` reads `category`+`value`,
/// cartesian charts read `x`+`y`).
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct ChartEncodings {
    /// Column holding the slice/category label (pie).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub category: Option<String>,

    /// Column holding the measure (pie, stat).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<String>,

    /// Column for the x axis (cartesian charts).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x: Option<String>,

    /// Columns for the y series (cartesian charts, one line/bar per column).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub y: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChartEncodings {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            category: None,
            value: None,
            x: None,
            y: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `category`.
    #[must_use]
    pub fn category(mut self, category: impl Into<String>) -> Self {
        self.category = Some(category.into());
        self
    }

    /// Sets `value`.
    #[must_use]
    pub fn value(mut self, value: impl Into<String>) -> Self {
        self.value = Some(value.into());
        self
    }

    /// Sets `x`.
    #[must_use]
    pub fn x(mut self, x: impl Into<String>) -> Self {
        self.x = Some(x.into());
        self
    }

    /// Sets `y`.
    #[must_use]
    pub fn y(mut self, y: impl Into<Vec<String>>) -> Self {
        self.y = Some(y.into());
        self
    }
}
