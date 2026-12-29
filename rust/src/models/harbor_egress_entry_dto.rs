// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, PartialEq)]
pub struct HarborEgressEntryDto {
    pub applied: Option<bool>,

    pub rule: EgressRuleDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborEgressEntryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rule: EgressRuleDto) -> Self {
        Self {
            applied: None,
            rule,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `applied`.
    #[must_use]
    pub fn applied(mut self, applied: impl Into<bool>) -> Self {
        self.applied = Some(applied.into());
        self
    }
}

impl crate::models::codec::Decode for HarborEgressEntryDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied")?;
        let field_1 = fields.required("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            rule: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborEgressEntryDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborEgressEntryDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborEgressEntryDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
