// this file is @generated
use super::style_token::StyleToken;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContrastResult {
    pub bg: StyleToken,

    pub fg: StyleToken,

    pub min: f64,

    pub pass: bool,

    /// Floored to two decimals.
    pub ratio: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContrastResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bg: impl Into<StyleToken>,
        fg: impl Into<StyleToken>,
        min: f64,
        pass: bool,
        ratio: f64,
    ) -> Self {
        Self {
            bg: bg.into(),
            fg: fg.into(),
            min,
            pass,
            ratio,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContrastResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bg")?;
        let field_1 = fields.required("fg")?;
        let field_2 = fields.required("min")?;
        let field_3 = fields.required("pass")?;
        let field_4 = fields.required("ratio")?;
        let rest = fields.rest()?;
        Ok(Self {
            bg: field_0,
            fg: field_1,
            min: field_2,
            pass: field_3,
            ratio: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContrastResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bg", &self.bg)?;
        out.put("fg", &self.fg)?;
        out.put("min", &self.min)?;
        out.put("pass", &self.pass)?;
        out.put("ratio", &self.ratio)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContrastResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContrastResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
