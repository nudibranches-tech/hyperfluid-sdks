// this file is @generated
use super::layer::Layer;

/// One row of the index (`yggdrasil_items`, or an edge seen as an item).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemRecord {
    pub hash: String,

    pub key: String,

    pub layer: Layer,

    /// Where it is written, relative to the repository root.
    pub path: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemRecord {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        hash: impl Into<String>,
        key: impl Into<String>,
        layer: impl Into<Layer>,
        path: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            hash: hash.into(),
            key: key.into(),
            layer: layer.into(),
            path: path.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemRecord {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("hash")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("layer")?;
        let field_3 = fields.required("path")?;
        let field_4 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            hash: field_0,
            key: field_1,
            layer: field_2,
            path: field_3,
            title: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemRecord {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("hash", &self.hash)?;
        out.put("key", &self.key)?;
        out.put("layer", &self.layer)?;
        out.put("path", &self.path)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemRecord {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemRecord {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
