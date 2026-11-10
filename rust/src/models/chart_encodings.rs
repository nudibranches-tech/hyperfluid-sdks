// this file is @generated

/// Maps result-set columns to visual channels. Which fields matter depends on
/// the chart type (`stat` reads `value`, `pie` reads `category`+`value`,
/// cartesian charts read `x`+`y`).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ChartEncodings {
    /// Column holding the slice/category label (pie).
    pub category: Option<String>,

    /// Column holding the measure (pie, stat).
    pub value: Option<String>,

    /// Column for the x axis (cartesian charts).
    pub x: Option<String>,

    /// Columns for the y series (cartesian charts, one line/bar per column).
    pub y: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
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

impl crate::models::codec::Decode for ChartEncodings {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("category")?;
        let field_1 = fields.optional("value")?;
        let field_2 = fields.optional("x")?;
        let field_3 = fields.optional("y")?;
        let rest = fields.rest()?;
        Ok(Self {
            category: field_0,
            value: field_1,
            x: field_2,
            y: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChartEncodings {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "category", &self.category)?;
        crate::models::codec::put_some(out, "value", &self.value)?;
        crate::models::codec::put_some(out, "x", &self.x)?;
        crate::models::codec::put_some(out, "y", &self.y)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChartEncodings {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChartEncodings {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
