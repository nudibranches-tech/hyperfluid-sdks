// this file is @generated
use super::edit_op::EditOp;

/// An item of a capability, checked.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventItemVariant {
    /// The item: Need `{text, shall}`, Rule `{text}`, Access `{role, entity, actions}`, Example
    /// `{need, rules, title, given, when, then}`.
    pub body: std::collections::HashMap<String, serde_json::Value>,

    pub capability: String,

    pub id: String,

    /// `need`, `rule`, `access` or `example`.
    pub kind: String,

    pub op: EditOp,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventItemVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        body: std::collections::HashMap<String, serde_json::Value>,
        capability: impl Into<String>,
        id: impl Into<String>,
        kind: impl Into<String>,
        op: impl Into<EditOp>,
    ) -> Self {
        Self {
            body,
            capability: capability.into(),
            id: id.into(),
            kind: kind.into(),
            op: op.into(),
            r#type: "item".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventItemVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("body")?;
        let field_1 = fields.required("capability")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("op")?;
        let field_5 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            body: field_0,
            capability: field_1,
            id: field_2,
            kind: field_3,
            op: field_4,
            r#type: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventItemVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("body", &self.body)?;
        out.put("capability", &self.capability)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("op", &self.op)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventItemVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventItemVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
