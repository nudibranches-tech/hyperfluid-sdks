// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    ygg_rule_condition_adds_resource_variant::YggRuleConditionAddsResourceVariant,
    ygg_rule_condition_always_variant::YggRuleConditionAlwaysVariant,
    ygg_rule_condition_external_variant::YggRuleConditionExternalVariant,
    ygg_rule_condition_over_budget_variant::YggRuleConditionOverBudgetVariant,
    ygg_rule_condition_uses_model_variant::YggRuleConditionUsesModelVariant,
};
use crate::models::codec;

/// What a version touches that a rule may ask about. Named `YggRuleCondition` in the API: another
/// schema of the console is called `Condition`.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum YggRuleCondition {
    External(YggRuleConditionExternalVariant),
    UsesModel(YggRuleConditionUsesModelVariant),
    AddsResource(YggRuleConditionAddsResourceVariant),
    OverBudget(YggRuleConditionOverBudgetVariant),
    Always(YggRuleConditionAlwaysVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl YggRuleCondition {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::External(_) => Some("external"),
            Self::UsesModel(_) => Some("uses_model"),
            Self::AddsResource(_) => Some("adds_resource"),
            Self::OverBudget(_) => Some("over_budget"),
            Self::Always(_) => Some("always"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<YggRuleConditionExternalVariant> for YggRuleCondition {
    fn from(value: YggRuleConditionExternalVariant) -> Self {
        Self::External(value)
    }
}

impl From<YggRuleConditionUsesModelVariant> for YggRuleCondition {
    fn from(value: YggRuleConditionUsesModelVariant) -> Self {
        Self::UsesModel(value)
    }
}

impl From<YggRuleConditionAddsResourceVariant> for YggRuleCondition {
    fn from(value: YggRuleConditionAddsResourceVariant) -> Self {
        Self::AddsResource(value)
    }
}

impl From<YggRuleConditionOverBudgetVariant> for YggRuleCondition {
    fn from(value: YggRuleConditionOverBudgetVariant) -> Self {
        Self::OverBudget(value)
    }
}

impl From<YggRuleConditionAlwaysVariant> for YggRuleCondition {
    fn from(value: YggRuleConditionAlwaysVariant) -> Self {
        Self::Always(value)
    }
}

impl Serialize for YggRuleCondition {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::External(value) => {
                codec::internally_tagged(serializer, "type", "external", value)
            }
            Self::UsesModel(value) => {
                codec::internally_tagged(serializer, "type", "uses_model", value)
            }
            Self::AddsResource(value) => {
                codec::internally_tagged(serializer, "type", "adds_resource", value)
            }
            Self::OverBudget(value) => {
                codec::internally_tagged(serializer, "type", "over_budget", value)
            }
            Self::Always(value) => codec::internally_tagged(serializer, "type", "always", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for YggRuleCondition {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "external" => Self::External(codec::from_value(value)?),
            "uses_model" => Self::UsesModel(codec::from_value(value)?),
            "adds_resource" => Self::AddsResource(codec::from_value(value)?),
            "over_budget" => Self::OverBudget(codec::from_value(value)?),
            "always" => Self::Always(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
