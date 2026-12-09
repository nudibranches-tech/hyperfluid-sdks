// this file is @generated
use super::layer::Layer;

/// A file of the Spec as the repository holds it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SpecFile {
    pub content: String,

    pub layer: Option<Layer>,

    pub path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpecFile {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(content: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            content: content.into(),
            layer: None,
            path: path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SpecFile {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("content")?;
        let field_1 = fields.optional("layer")?;
        let field_2 = fields.required("path")?;
        let rest = fields.rest()?;
        Ok(Self {
            content: field_0,
            layer: field_1,
            path: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpecFile {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("content", &self.content)?;
        crate::models::codec::put_some(out, "layer", &self.layer)?;
        out.put("path", &self.path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpecFile {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpecFile {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
