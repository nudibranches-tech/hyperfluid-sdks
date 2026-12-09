// this file is @generated
use super::{ai_drafted::AiDrafted, delta_op::DeltaOp, layer::Layer};

/// One item that differs between two Specs read from git: its hash before and after, which is what
/// approvals bind to (ADR-0060 D7). Edges are items.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemDelta {
    pub ai_drafted: Option<AiDrafted>,

    /// The item as the Change leaves it (absent for an item it removes).
    pub body_after: Option<serde_json::Value>,

    /// The item as it was before (absent for an item the Change adds): what the before/after of
    /// the item drawer shows, field by field.
    pub body_before: Option<serde_json::Value>,

    pub hash_after: Option<String>,

    pub hash_before: Option<String>,

    pub key: String,

    pub layer: Layer,

    pub op: DeltaOp,

    /// Where it is written (`openspec/specs/<feature>/spec.md`, or the Change's delta file): the
    /// feature it belongs to.
    pub path: Option<String>,

    /// The item in words: as the Change leaves it, or as it was for an item it removes.
    pub title: Option<String>,

    /// The words it had before, when the Change rewrote them.
    pub title_before: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemDelta {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, layer: impl Into<Layer>, op: impl Into<DeltaOp>) -> Self {
        Self {
            ai_drafted: None,
            body_after: None,
            body_before: None,
            hash_after: None,
            hash_before: None,
            key: key.into(),
            layer: layer.into(),
            op: op.into(),
            path: None,
            title: None,
            title_before: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemDelta {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ai_drafted")?;
        let field_1 = fields.optional("body_after")?;
        let field_2 = fields.optional("body_before")?;
        let field_3 = fields.optional("hash_after")?;
        let field_4 = fields.optional("hash_before")?;
        let field_5 = fields.required("key")?;
        let field_6 = fields.required("layer")?;
        let field_7 = fields.required("op")?;
        let field_8 = fields.optional("path")?;
        let field_9 = fields.optional("title")?;
        let field_10 = fields.optional("title_before")?;
        let rest = fields.rest()?;
        Ok(Self {
            ai_drafted: field_0,
            body_after: field_1,
            body_before: field_2,
            hash_after: field_3,
            hash_before: field_4,
            key: field_5,
            layer: field_6,
            op: field_7,
            path: field_8,
            title: field_9,
            title_before: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemDelta {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ai_drafted", &self.ai_drafted)?;
        crate::models::codec::put_some(out, "body_after", &self.body_after)?;
        crate::models::codec::put_some(out, "body_before", &self.body_before)?;
        crate::models::codec::put_some(out, "hash_after", &self.hash_after)?;
        crate::models::codec::put_some(out, "hash_before", &self.hash_before)?;
        out.put("key", &self.key)?;
        out.put("layer", &self.layer)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::put_some(out, "title_before", &self.title_before)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemDelta {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemDelta {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
