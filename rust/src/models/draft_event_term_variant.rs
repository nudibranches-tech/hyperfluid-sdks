// this file is @generated
use super::{edit_op::EditOp, term::Term};

/// A word of the product. `term` is absent for a remove.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventTermVariant {
    pub id: String,

    pub op: EditOp,

    pub term: Option<Term>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventTermVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, op: impl Into<EditOp>) -> Self {
        Self {
            id: id.into(),
            op: op.into(),
            term: None,
            r#type: "term".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventTermVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("op")?;
        let field_2 = fields.optional("term")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            op: field_1,
            term: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventTermVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "term", &self.term)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventTermVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventTermVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
