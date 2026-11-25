// this file is @generated
use super::declared_kind::DeclaredKind;

/// The declared object that allows an edge: what removing makes it stop.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeclaredBy {
    pub kind: DeclaredKind,

    /// The service link's name, or the exposed resource's name.
    pub name: String,

    /// For a public endpoint, the resource that exposes it.
    pub resource_kind: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredBy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<DeclaredKind>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            resource_kind: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeclaredBy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("resource_kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            resource_kind: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeclaredBy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeclaredBy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeclaredBy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
