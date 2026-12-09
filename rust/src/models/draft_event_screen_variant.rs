// this file is @generated
use super::{edit_op::EditOp, screen::Screen};

/// A page of a feature, with its states. `screen` is absent for a remove.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventScreenVariant {
    pub capability: String,

    pub id: String,

    pub op: EditOp,

    pub screen: Option<Screen>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventScreenVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        id: impl Into<String>,
        op: impl Into<EditOp>,
    ) -> Self {
        Self {
            capability: capability.into(),
            id: id.into(),
            op: op.into(),
            screen: None,
            r#type: "screen".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventScreenVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("op")?;
        let field_3 = fields.optional("screen")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            id: field_1,
            op: field_2,
            screen: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventScreenVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("id", &self.id)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "screen", &self.screen)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventScreenVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventScreenVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
