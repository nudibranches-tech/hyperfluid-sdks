// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionValidationError {
    pub code: Option<String>,

    pub document: Option<i64>,

    pub pointer: String,

    /// `HC001` to `HC012`.
    pub rule: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionValidationError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pointer: impl Into<String>, rule: impl Into<String>) -> Self {
        Self {
            code: None,
            document: None,
            pointer: pointer.into(),
            rule: rule.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionValidationError {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code")?;
        let field_1 = fields.optional("document")?;
        let field_2 = fields.required("pointer")?;
        let field_3 = fields.required("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            document: field_1,
            pointer: field_2,
            rule: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionValidationError {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code", &self.code)?;
        crate::models::codec::put_some(out, "document", &self.document)?;
        out.put("pointer", &self.pointer)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionValidationError {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionValidationError {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
