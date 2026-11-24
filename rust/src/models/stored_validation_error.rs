// this file is @generated
use super::rule_id::RuleId;

/// The stored and served form of a [`ValidationError`] (the run row's
/// `validation_errors`): the same two strings, readable back.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StoredValidationError {
    pub pointer: String,

    pub rule: RuleId,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StoredValidationError {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(pointer: impl Into<String>, rule: impl Into<RuleId>) -> Self {
        Self {
            pointer: pointer.into(),
            rule: rule.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StoredValidationError {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("pointer")?;
        let field_1 = fields.required("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            pointer: field_0,
            rule: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StoredValidationError {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("pointer", &self.pointer)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StoredValidationError {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StoredValidationError {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
