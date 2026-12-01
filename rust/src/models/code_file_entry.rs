// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeFileEntry {
    /// Ignored by the repository's `.gitignore`.
    pub ignored: bool,

    pub is_dir: bool,

    pub name: String,

    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeFileEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ignored: bool,
        is_dir: bool,
        name: impl Into<String>,
        path: impl Into<String>,
    ) -> Self {
        Self {
            ignored,
            is_dir,
            name: name.into(),
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeFileEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ignored")?;
        let field_1 = fields.required("is_dir")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            ignored: field_0,
            is_dir: field_1,
            name: field_2,
            path: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeFileEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ignored", &self.ignored)?;
        out.put("is_dir", &self.is_dir)?;
        out.put("name", &self.name)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeFileEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeFileEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
