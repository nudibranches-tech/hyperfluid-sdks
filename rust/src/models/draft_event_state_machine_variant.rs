// this file is @generated
use super::{edit_op::EditOp, transition::Transition};

/// The states the records of an entity go through.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventStateMachineVariant {
    pub capability: String,

    pub entity: String,

    pub id: String,

    pub initial: String,

    pub op: EditOp,

    pub states: Vec<String>,

    pub transitions: Vec<Transition>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventStateMachineVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capability: impl Into<String>,
        entity: impl Into<String>,
        id: impl Into<String>,
        initial: impl Into<String>,
        op: impl Into<EditOp>,
        states: Vec<String>,
        transitions: Vec<Transition>,
    ) -> Self {
        Self {
            capability: capability.into(),
            entity: entity.into(),
            id: id.into(),
            initial: initial.into(),
            op: op.into(),
            states,
            transitions,
            r#type: "state_machine".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventStateMachineVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capability")?;
        let field_1 = fields.required("entity")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("initial")?;
        let field_4 = fields.required("op")?;
        let field_5 = fields.required("states")?;
        let field_6 = fields.required("transitions")?;
        let field_7 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            capability: field_0,
            entity: field_1,
            id: field_2,
            initial: field_3,
            op: field_4,
            states: field_5,
            transitions: field_6,
            r#type: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventStateMachineVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capability", &self.capability)?;
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("initial", &self.initial)?;
        out.put("op", &self.op)?;
        out.put("states", &self.states)?;
        out.put("transitions", &self.transitions)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventStateMachineVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventStateMachineVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
