// this file is @generated

/// What the Yggdrasil UI ships, parsed from its `tokens.css` ([`values::StyleDefaults::shipped`]).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleDefaults {
    pub colors: std::collections::HashMap<String, String>,

    pub density_pct: i32,

    pub font_stack: String,

    pub radius_px: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleDefaults {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        colors: std::collections::HashMap<String, String>,
        density_pct: i32,
        font_stack: impl Into<String>,
        radius_px: i32,
    ) -> Self {
        Self {
            colors,
            density_pct,
            font_stack: font_stack.into(),
            radius_px,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleDefaults {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("colors")?;
        let field_1 = fields.required("density_pct")?;
        let field_2 = fields.required("font_stack")?;
        let field_3 = fields.required("radius_px")?;
        let rest = fields.rest()?;
        Ok(Self {
            colors: field_0,
            density_pct: field_1,
            font_stack: field_2,
            radius_px: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleDefaults {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("colors", &self.colors)?;
        out.put("density_pct", &self.density_pct)?;
        out.put("font_stack", &self.font_stack)?;
        out.put("radius_px", &self.radius_px)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleDefaults {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleDefaults {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
