// this file is @generated
use super::{edit_op::EditOp, spec_role::SpecRole};

/// A Role of the product: who uses it and what they come to do. `role` is absent for a remove.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventRoleVariant {
    pub id: String,

    pub op: EditOp,

    pub role: Option<SpecRole>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventRoleVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, op: impl Into<EditOp>) -> Self {
        Self {
            id: id.into(),
            op: op.into(),
            role: None,
            r#type: "role".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventRoleVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("op")?;
        let field_2 = fields.optional("role")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            op: field_1,
            role: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventRoleVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "role", &self.role)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventRoleVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventRoleVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
