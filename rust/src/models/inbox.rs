// this file is @generated
use super::{inbox_item::InboxItem, inbox_unread::InboxUnread};

/// What `GET inbox` returns.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Inbox {
    /// What waits on the caller, the oldest first.
    pub items: Vec<InboxItem>,

    /// The first step of each product that waits on a person, the caller or not: the catalog's
    /// "Next" column. A product with none is absent.
    pub next: Vec<InboxItem>,

    /// Changes, or whole products, whose state could not be read.
    pub unread: Vec<InboxUnread>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Inbox {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<InboxItem>, next: Vec<InboxItem>, unread: Vec<InboxUnread>) -> Self {
        Self {
            items,
            next,
            unread,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Inbox {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("next")?;
        let field_2 = fields.required("unread")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            next: field_1,
            unread: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Inbox {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("next", &self.next)?;
        out.put("unread", &self.unread)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Inbox {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Inbox {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
