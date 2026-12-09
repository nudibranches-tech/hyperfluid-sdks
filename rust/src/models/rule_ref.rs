// this file is @generated

/// A rule at the version it was evaluated in: what the audit trail of an apply or a Production
/// pin records, so that a rule switched off then on around it shows.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleRef {
    pub rule_id: uuid::Uuid,

    pub rule_version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rule_id: uuid::Uuid, rule_version: i32) -> Self {
        Self {
            rule_id,
            rule_version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("rule_id")?;
        let field_1 = fields.required("rule_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            rule_id: field_0,
            rule_version: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("rule_id", &self.rule_id)?;
        out.put("rule_version", &self.rule_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
