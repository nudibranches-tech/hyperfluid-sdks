// this file is @generated
use super::{
    decision::Decision, entity::Entity, hook::Hook, interface::Interface,
    state_machine::StateMachine,
};

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct TechnicalSpec {
    pub decisions: Option<Vec<Decision>>,

    pub entities: Option<Vec<Entity>>,

    pub hooks: Option<Vec<Hook>>,

    pub interfaces: Option<Vec<Interface>>,

    pub state_machines: Option<Vec<StateMachine>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TechnicalSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            decisions: None,
            entities: None,
            hooks: None,
            interfaces: None,
            state_machines: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TechnicalSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("decisions")?;
        let field_1 = fields.optional("entities")?;
        let field_2 = fields.optional("hooks")?;
        let field_3 = fields.optional("interfaces")?;
        let field_4 = fields.optional("state_machines")?;
        let rest = fields.rest()?;
        Ok(Self {
            decisions: field_0,
            entities: field_1,
            hooks: field_2,
            interfaces: field_3,
            state_machines: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TechnicalSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "decisions", &self.decisions)?;
        crate::models::codec::put_some(out, "entities", &self.entities)?;
        crate::models::codec::put_some(out, "hooks", &self.hooks)?;
        crate::models::codec::put_some(out, "interfaces", &self.interfaces)?;
        crate::models::codec::put_some(out, "state_machines", &self.state_machines)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TechnicalSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TechnicalSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
