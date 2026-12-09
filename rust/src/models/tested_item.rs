// this file is @generated
use super::{example::Example, item_kind::ItemKind};

/// A Spec item a test of the Build proves, as the Spec at the built commit states it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TestedItem {
    /// The feature it is written in, as the Spec page names it (`?capability=`).
    pub capability: Option<String>,

    pub example: Option<Example>,

    pub id: String,

    /// `<node>/<kind>/<id>`, as `BuildTest.item_keys` names it.
    pub key: String,

    pub kind: ItemKind,

    /// The Rule's text, when the item is a Rule.
    pub rule: Option<String>,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestedItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        key: impl Into<String>,
        kind: impl Into<ItemKind>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            capability: None,
            example: None,
            id: id.into(),
            key: key.into(),
            kind: kind.into(),
            rule: None,
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TestedItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("capability")?;
        let field_1 = fields.optional("example")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.optional("rule")?;
        let field_6 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            example: field_1,
            id: field_2,
            key: field_3,
            kind: field_4,
            rule: field_5,
            title: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestedItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "capability", &self.capability)?;
        crate::models::codec::put_some(out, "example", &self.example)?;
        out.put("id", &self.id)?;
        out.put("key", &self.key)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "rule", &self.rule)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestedItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestedItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
