// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    security_policy_value_bool_variant::SecurityPolicyValueBoolVariant,
    security_policy_value_choice_variant::SecurityPolicyValueChoiceVariant,
    security_policy_value_integer_variant::SecurityPolicyValueIntegerVariant,
    security_policy_value_string_list_variant::SecurityPolicyValueStringListVariant,
};
use crate::models::codec;

/// A policy value, tagged with its kind so a stored value that no longer
/// matches its policy's kind is detected instead of misread.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum SecurityPolicyValue {
    Bool(SecurityPolicyValueBoolVariant),
    Choice(SecurityPolicyValueChoiceVariant),
    StringList(SecurityPolicyValueStringListVariant),
    Integer(SecurityPolicyValueIntegerVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl SecurityPolicyValue {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Bool(_) => Some("bool"),
            Self::Choice(_) => Some("choice"),
            Self::StringList(_) => Some("string_list"),
            Self::Integer(_) => Some("integer"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<SecurityPolicyValueBoolVariant> for SecurityPolicyValue {
    fn from(value: SecurityPolicyValueBoolVariant) -> Self {
        Self::Bool(value)
    }
}

impl From<SecurityPolicyValueChoiceVariant> for SecurityPolicyValue {
    fn from(value: SecurityPolicyValueChoiceVariant) -> Self {
        Self::Choice(value)
    }
}

impl From<SecurityPolicyValueStringListVariant> for SecurityPolicyValue {
    fn from(value: SecurityPolicyValueStringListVariant) -> Self {
        Self::StringList(value)
    }
}

impl From<SecurityPolicyValueIntegerVariant> for SecurityPolicyValue {
    fn from(value: SecurityPolicyValueIntegerVariant) -> Self {
        Self::Integer(value)
    }
}

impl Serialize for SecurityPolicyValue {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Bool(value) => codec::internally_tagged(serializer, "type", "bool", value),
            Self::Choice(value) => codec::internally_tagged(serializer, "type", "choice", value),
            Self::StringList(value) => {
                codec::internally_tagged(serializer, "type", "string_list", value)
            }
            Self::Integer(value) => codec::internally_tagged(serializer, "type", "integer", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for SecurityPolicyValue {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "bool" => Self::Bool(codec::from_value(value)?),
            "choice" => Self::Choice(codec::from_value(value)?),
            "string_list" => Self::StringList(codec::from_value(value)?),
            "integer" => Self::Integer(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
