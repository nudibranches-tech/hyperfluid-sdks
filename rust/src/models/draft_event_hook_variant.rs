// this file is @generated
use super::edit_op::EditOp;

/// Where the code enforces a rule: on create, update or a transition of an entity.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventHookVariant {
    pub capability: String,

    pub entity: String,

    pub id: String,

    pub on: String,

    pub op: EditOp,

    pub rule: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventHookVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        entity: impl Into<String>,
        id: impl Into<String>,
        on: impl Into<String>,
        op: impl Into<EditOp>,
        rule: impl Into<String>,
    ) -> Self {
        Self {
            capability: capability.into(),
            entity: entity.into(),
            id: id.into(),
            on: on.into(),
            op: op.into(),
            rule: rule.into(),
            r#type: "hook".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventHookVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("entity")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("on")?;
        let field_4 = fields.required("op")?;
        let field_5 = fields.required("rule")?;
        let field_6 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            entity: field_1,
            id: field_2,
            on: field_3,
            op: field_4,
            rule: field_5,
            r#type: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventHookVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("on", &self.on)?;
        out.put("op", &self.op)?;
        out.put("rule", &self.rule)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventHookVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventHookVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
