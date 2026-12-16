// this file is @generated
use super::style_font::StyleFont;

/// What a designer sets. Every field is optional: absent means the Yggdrasil UI default.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct StyleValues {
    pub colors: Option<std::collections::HashMap<String, String>>,

    /// 75 to 150, in steps of 5.
    pub density_pct: Option<i32>,

    pub font: Option<StyleFont>,

    /// 0 to 24 px.
    pub radius_px: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleValues {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            colors: None,
            density_pct: None,
            font: None,
            radius_px: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `colors`.
    #[must_use]
    pub fn colors(mut self, colors: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.colors = Some(colors.into());
        self
    }

    /// Sets `density_pct`.
    #[must_use]
    pub fn density_pct(mut self, density_pct: impl Into<i32>) -> Self {
        self.density_pct = Some(density_pct.into());
        self
    }

    /// Sets `font`.
    #[must_use]
    pub fn font(mut self, font: impl Into<StyleFont>) -> Self {
        self.font = Some(font.into());
        self
    }

    /// Sets `radius_px`.
    #[must_use]
    pub fn radius_px(mut self, radius_px: impl Into<i32>) -> Self {
        self.radius_px = Some(radius_px.into());
        self
    }
}

impl crate::models::codec::Decode for StyleValues {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("colors")?;
        let field_1 = fields.optional("density_pct")?;
        let field_2 = fields.optional("font")?;
        let field_3 = fields.optional("radius_px")?;
        let rest = fields.rest()?;
        Ok(Self {
            colors: field_0,
            density_pct: field_1,
            font: field_2,
            radius_px: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleValues {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "colors", &self.colors)?;
        crate::models::codec::put_some(out, "density_pct", &self.density_pct)?;
        crate::models::codec::put_some(out, "font", &self.font)?;
        crate::models::codec::put_some(out, "radius_px", &self.radius_px)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleValues {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleValues {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
