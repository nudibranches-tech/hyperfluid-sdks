// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeChange {
    pub file_name: String,

    pub fixed_code: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(file_name: impl Into<String>, fixed_code: impl Into<String>) -> Self {
        Self {
            file_name: file_name.into(),
            fixed_code: fixed_code.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("file_name")?;
        let field_1 = fields.required("fixed_code")?;
        let rest = fields.rest()?;
        Ok(Self {
            file_name: field_0,
            fixed_code: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("file_name", &self.file_name)?;
        out.put("fixed_code", &self.fixed_code)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
