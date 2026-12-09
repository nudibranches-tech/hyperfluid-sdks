// this file is @generated
use super::ygg_rule_condition::YggRuleCondition;

/// The fact that made a rule fire, with the items of the new version it is about: the parts,
/// resources or models that are new or changed, the cost, nothing for a yes/no fact.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FactHeld {
    pub condition: YggRuleCondition,

    pub items: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FactHeld {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(condition: impl Into<YggRuleCondition>, items: Vec<String>) -> Self {
        Self {
            condition: condition.into(),
            items,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FactHeld {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("condition")?;
        let field_1 = fields.required("items")?;
        let rest = fields.rest()?;
        Ok(Self {
            condition: field_0,
            items: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FactHeld {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("condition", &self.condition)?;
        out.put("items", &self.items)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FactHeld {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FactHeld {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
