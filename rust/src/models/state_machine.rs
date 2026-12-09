// this file is @generated
use super::transition::Transition;

#[derive(Clone, Debug, PartialEq)]
pub struct StateMachine {
    pub entity: String,

    pub id: String,

    pub initial: String,

    pub states: Vec<String>,

    pub transitions: Vec<Transition>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StateMachine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entity: impl Into<String>,
        id: impl Into<String>,
        initial: impl Into<String>,
        states: Vec<String>,
        transitions: Vec<Transition>,
    ) -> Self {
        Self {
            entity: entity.into(),
            id: id.into(),
            initial: initial.into(),
            states,
            transitions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StateMachine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entity")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("initial")?;
        let field_3 = fields.required("states")?;
        let field_4 = fields.required("transitions")?;
        let rest = fields.rest()?;
        Ok(Self {
            entity: field_0,
            id: field_1,
            initial: field_2,
            states: field_3,
            transitions: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StateMachine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("initial", &self.initial)?;
        out.put("states", &self.states)?;
        out.put("transitions", &self.transitions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StateMachine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StateMachine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
