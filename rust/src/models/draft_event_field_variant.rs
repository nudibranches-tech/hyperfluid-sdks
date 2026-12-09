// this file is @generated
use super::{edit_op::EditOp, field_kind::FieldKind};

/// A field of an entity.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventFieldVariant {
    pub capability: String,

    pub entity: String,

    pub id: String,

    pub kind: FieldKind,

    pub label: String,

    pub op: EditOp,

    pub refers_to: Option<String>,

    pub required: bool,

    pub r#type: String,

    pub values: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventFieldVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        entity: impl Into<String>,
        id: impl Into<String>,
        kind: impl Into<FieldKind>,
        label: impl Into<String>,
        op: impl Into<EditOp>,
        required: bool,
        values: Vec<String>,
    ) -> Self {
        Self {
            capability: capability.into(),
            entity: entity.into(),
            id: id.into(),
            kind: kind.into(),
            label: label.into(),
            op: op.into(),
            refers_to: None,
            required,
            r#type: "field".into(),
            values,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventFieldVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("entity")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("label")?;
        let field_5 = fields.required("op")?;
        let field_6 = fields.optional("refers_to")?;
        let field_7 = fields.required("required")?;
        let field_8 = fields.required("type")?;
        let field_9 = fields.required("values")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            entity: field_1,
            id: field_2,
            kind: field_3,
            label: field_4,
            op: field_5,
            refers_to: field_6,
            required: field_7,
            r#type: field_8,
            values: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventFieldVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("label", &self.label)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "refers_to", &self.refers_to)?;
        out.put("required", &self.required)?;
        out.put("type", &self.r#type)?;
        out.put("values", &self.values)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventFieldVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventFieldVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
