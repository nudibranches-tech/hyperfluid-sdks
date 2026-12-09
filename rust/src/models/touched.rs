// this file is @generated
use super::{layer::Layer, touched_item::TouchedItem};

/// A node the Change touches, in which layers, and which items.
#[derive(Clone, Debug, PartialEq)]
pub struct Touched {
    pub items: Vec<TouchedItem>,

    pub layers: Vec<Layer>,

    pub node: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Touched {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<TouchedItem>, layers: Vec<Layer>, node: impl Into<String>) -> Self {
        Self {
            items,
            layers,
            node: node.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Touched {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("layers")?;
        let field_2 = fields.required("node")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            layers: field_1,
            node: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Touched {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("layers", &self.layers)?;
        out.put("node", &self.node)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Touched {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Touched {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
