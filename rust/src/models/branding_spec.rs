// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct BrandingSpec {
    /// `#rrggbb`. Absent = platform default.
    pub accent_color: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BrandingSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            accent_color: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accent_color`.
    #[must_use]
    pub fn accent_color(mut self, accent_color: impl Into<String>) -> Self {
        self.accent_color = Some(accent_color.into());
        self
    }
}

impl crate::models::codec::Decode for BrandingSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accentColor")?;
        let rest = fields.rest()?;
        Ok(Self {
            accent_color: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BrandingSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accentColor", &self.accent_color)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BrandingSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BrandingSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
