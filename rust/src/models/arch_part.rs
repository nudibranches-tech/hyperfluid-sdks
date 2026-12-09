// this file is @generated
use super::{fact_origin::FactOrigin, part_kind::PartKind};

/// A deployable part: what builds it, what the Spec says of it, what it runs on.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchPart {
    pub built_from: Option<FactOrigin>,

    pub declared_in: Option<FactOrigin>,

    pub health: Option<String>,

    /// The base image (`python:3.12-slim`).
    pub image: Option<String>,

    pub kind: Option<PartKind>,

    pub port: Option<i32>,

    /// "Python 3.12", read from the Dockerfile's base image.
    pub runtime: Option<String>,

    pub runtime_from: Option<FactOrigin>,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchPart {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(slug: impl Into<String>) -> Self {
        Self {
            built_from: None,
            declared_in: None,
            health: None,
            image: None,
            kind: None,
            port: None,
            runtime: None,
            runtime_from: None,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchPart {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("built_from")?;
        let field_1 = fields.optional("declared_in")?;
        let field_2 = fields.optional("health")?;
        let field_3 = fields.optional("image")?;
        let field_4 = fields.optional("kind")?;
        let field_5 = fields.optional("port")?;
        let field_6 = fields.optional("runtime")?;
        let field_7 = fields.optional("runtime_from")?;
        let field_8 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            built_from: field_0,
            declared_in: field_1,
            health: field_2,
            image: field_3,
            kind: field_4,
            port: field_5,
            runtime: field_6,
            runtime_from: field_7,
            slug: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchPart {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "built_from", &self.built_from)?;
        crate::models::codec::put_some(out, "declared_in", &self.declared_in)?;
        crate::models::codec::put_some(out, "health", &self.health)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        crate::models::codec::put_some(out, "kind", &self.kind)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::put_some(out, "runtime", &self.runtime)?;
        crate::models::codec::put_some(out, "runtime_from", &self.runtime_from)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchPart {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchPart {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
