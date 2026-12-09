// this file is @generated
use super::edit_op::EditOp;

/// An entity of a capability: a kind of record the product keeps.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventEntityVariant {
    pub capability: String,

    pub id: String,

    pub label: String,

    pub op: EditOp,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventEntityVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        id: impl Into<String>,
        label: impl Into<String>,
        op: impl Into<EditOp>,
    ) -> Self {
        Self {
            capability: capability.into(),
            id: id.into(),
            label: label.into(),
            op: op.into(),
            r#type: "entity".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventEntityVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("label")?;
        let field_3 = fields.required("op")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            id: field_1,
            label: field_2,
            op: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventEntityVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("id", &self.id)?;
        out.put("label", &self.label)?;
        out.put("op", &self.op)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventEntityVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventEntityVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
