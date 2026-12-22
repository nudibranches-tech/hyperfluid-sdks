// this file is @generated

/// Audit payload for a change of one of the organization's own security rules. Values are
/// written as text (`24`, `true`…) so the event enum keeps its `Eq` derive.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SecurityRuleChangedLog {
    /// The value that applied before the change (the organization's, the platform default or
    /// the built-in one).
    pub previous: String,

    /// The rule's key, for example `llm_async_retention_hours`.
    pub rule: String,

    /// The organization's own value after the change.
    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecurityRuleChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        previous: impl Into<String>,
        rule: impl Into<String>,
        value: impl Into<String>,
    ) -> Self {
        Self {
            previous: previous.into(),
            rule: rule.into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecurityRuleChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("previous")?;
        let field_1 = fields.required("rule")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            previous: field_0,
            rule: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecurityRuleChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("previous", &self.previous)?;
        out.put("rule", &self.rule)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecurityRuleChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecurityRuleChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
