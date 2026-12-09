// this file is @generated
use super::part_kind::PartKind;

/// A Part as the repository declares it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PartDecl {
    pub kind: PartKind,

    pub name: String,

    /// Its directory, relative to the product's path.
    pub path: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PartDecl {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<PartKind>,
        name: impl Into<String>,
        path: impl Into<String>,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            path: path.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PartDecl {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            path: field_2,
            slug: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PartDecl {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("path", &self.path)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PartDecl {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PartDecl {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
