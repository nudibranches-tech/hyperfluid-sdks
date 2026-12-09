// this file is @generated
use super::inbox_change::InboxChange;

/// A Change whose next action could not be read, or a product whose Changes and releases could
/// not be: listed, never silently left out.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InboxUnread {
    pub change: Option<InboxChange>,

    pub product_id: uuid::Uuid,

    pub product_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InboxUnread {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(product_id: uuid::Uuid, product_name: impl Into<String>) -> Self {
        Self {
            change: None,
            product_id,
            product_name: product_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InboxUnread {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("change")?;
        let field_1 = fields.required("product_id")?;
        let field_2 = fields.required("product_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            change: field_0,
            product_id: field_1,
            product_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InboxUnread {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "change", &self.change)?;
        out.put("product_id", &self.product_id)?;
        out.put("product_name", &self.product_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InboxUnread {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InboxUnread {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
