// this file is @generated
use super::template_resource_kind::TemplateResourceKind;

/// A platform resource a template provisions.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemplateResource {
    pub kind: TemplateResourceKind,

    /// The resource's id in the Spec (`db`, `files`); each environment's resource is named after
    /// it and the product (`ygg-<slug>-db`).
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplateResource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<TemplateResourceKind>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemplateResource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemplateResource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemplateResource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemplateResource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
