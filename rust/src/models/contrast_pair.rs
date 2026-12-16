// this file is @generated
use super::style_token::StyleToken;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContrastPair {
    pub bg: StyleToken,

    pub fg: StyleToken,

    pub min: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContrastPair {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bg: impl Into<StyleToken>, fg: impl Into<StyleToken>, min: f64) -> Self {
        Self {
            bg: bg.into(),
            fg: fg.into(),
            min,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContrastPair {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bg")?;
        let field_1 = fields.required("fg")?;
        let field_2 = fields.required("min")?;
        let rest = fields.rest()?;
        Ok(Self {
            bg: field_0,
            fg: field_1,
            min: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContrastPair {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bg", &self.bg)?;
        out.put("fg", &self.fg)?;
        out.put("min", &self.min)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContrastPair {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContrastPair {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
