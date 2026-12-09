// this file is @generated
use super::layer::Layer;

/// A comment on a Change: about the whole Change, one layer, or one Spec item.
#[derive(Clone, Debug, PartialEq)]
pub struct CommentRequest {
    /// 1 to 4000 characters once trimmed.
    pub body: String,

    /// The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one.
    pub item: Option<Option<String>>,

    pub layer: Option<Option<Layer>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CommentRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(body: impl Into<String>) -> Self {
        Self {
            body: body.into(),
            item: None,
            layer: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `item`.
    #[must_use]
    pub fn item(mut self, item: impl Into<String>) -> Self {
        self.item = Some(Some(item.into()));
        self
    }

    /// Sends `item` as `null`, clearing it.
    #[must_use]
    pub fn clear_item(mut self) -> Self {
        self.item = Some(None);
        self
    }

    /// Sets `layer`.
    #[must_use]
    pub fn layer(mut self, layer: impl Into<Layer>) -> Self {
        self.layer = Some(Some(layer.into()));
        self
    }

    /// Sends `layer` as `null`, clearing it.
    #[must_use]
    pub fn clear_layer(mut self) -> Self {
        self.layer = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CommentRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body")?;
        let field_1 = fields.nullable("item")?;
        let field_2 = fields.nullable("layer")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            item: field_1,
            layer: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CommentRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body", &self.body)?;
        crate::models::codec::put_some(out, "item", &self.item)?;
        crate::models::codec::put_some(out, "layer", &self.layer)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CommentRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CommentRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
