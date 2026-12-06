// this file is @generated

/// An environment a member may find by name.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EnvironmentDirectoryEntry {
    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EnvironmentDirectoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EnvironmentDirectoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            slug: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EnvironmentDirectoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EnvironmentDirectoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EnvironmentDirectoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
