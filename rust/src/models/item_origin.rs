// this file is @generated
use super::{item_step::ItemStep, release_ref::ReleaseRef};

/// Where one item of the Spec comes from: every version that changed it up to the version read,
/// oldest first, and the first release that ran it as it reads there in Production.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemOrigin {
    pub history: Vec<ItemStep>,

    /// `<node>/<kind>/<id>`, as the items of the Spec are keyed.
    pub key: String,

    pub live_since: Option<ReleaseRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemOrigin {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(history: Vec<ItemStep>, key: impl Into<String>) -> Self {
        Self {
            history,
            key: key.into(),
            live_since: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemOrigin {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("history")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.optional("live_since")?;
        let rest = fields.rest()?;
        Ok(Self {
            history: field_0,
            key: field_1,
            live_since: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemOrigin {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("history", &self.history)?;
        out.put("key", &self.key)?;
        crate::models::codec::put_some(out, "live_since", &self.live_since)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemOrigin {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemOrigin {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
