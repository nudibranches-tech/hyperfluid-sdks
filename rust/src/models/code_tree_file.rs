// this file is @generated

/// A file of a listing.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeTreeFile {
    /// From the repository root.
    pub path: String,

    pub size: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeTreeFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path: impl Into<String>, size: i64) -> Self {
        Self {
            path: path.into(),
            size,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeTreeFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("path")?;
        let field_1 = fields.required("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            path: field_0,
            size: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeTreeFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("path", &self.path)?;
        out.put("size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeTreeFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeTreeFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
