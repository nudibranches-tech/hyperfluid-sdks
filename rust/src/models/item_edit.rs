// this file is @generated
use super::{edit_kind::EditKind, edit_op::EditOp};

/// One edit of one item. `body` is the item as the caller wants it, by kind:
/// Need `{text, shall}`, Rule `{text}`, Example `{need, rules, given, when, then, title?}`,
/// Access `{role, entity, actions}`, Entity `{label, fields, id?}` (each field `{label, kind,
/// required?, values?, refers_to?, id?}`), Decision `{title, text?, status}`, Resource `{id, part,
/// kind, name, config?, existing?, previews?}` (as `resources.yaml` writes it; a modify keeps its
/// id and its kind).
#[derive(Clone, Debug, PartialEq)]
pub struct ItemEdit {
    pub body: Option<serde_json::Value>,

    /// The capability (`specs/<capability>/`) the item is written in.
    pub capability: String,

    /// The item's hash as the caller read it: an item that changed since is 409 `item_moved`.
    pub expected_hash: Option<String>,

    /// The item to modify or remove; absent for an add, which gets the next display id.
    pub item_id: Option<String>,

    pub kind: EditKind,

    pub op: EditOp,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemEdit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        kind: impl Into<EditKind>,
        op: impl Into<EditOp>,
    ) -> Self {
        Self {
            body: None,
            capability: capability.into(),
            expected_hash: None,
            item_id: None,
            kind: kind.into(),
            op: op.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `body`.
    #[must_use]
    pub fn body(mut self, body: impl Into<serde_json::Value>) -> Self {
        self.body = Some(body.into());
        self
    }

    /// Sets `expected_hash`.
    #[must_use]
    pub fn expected_hash(mut self, expected_hash: impl Into<String>) -> Self {
        self.expected_hash = Some(expected_hash.into());
        self
    }

    /// Sets `item_id`.
    #[must_use]
    pub fn item_id(mut self, item_id: impl Into<String>) -> Self {
        self.item_id = Some(item_id.into());
        self
    }
}

impl crate::models::codec::Decode for ItemEdit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("body")?;
        let field_1 = fields.required("capability")?;
        let field_2 = fields.optional("expected_hash")?;
        let field_3 = fields.optional("item_id")?;
        let field_4 = fields.required("kind")?;
        let field_5 = fields.required("op")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            capability: field_1,
            expected_hash: field_2,
            item_id: field_3,
            kind: field_4,
            op: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemEdit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "body", &self.body)?;
        out.put("capability", &self.capability)?;
        crate::models::codec::put_some(out, "expected_hash", &self.expected_hash)?;
        crate::models::codec::put_some(out, "item_id", &self.item_id)?;
        out.put("kind", &self.kind)?;
        out.put("op", &self.op)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemEdit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemEdit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
