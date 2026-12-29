// this file is @generated
use super::egress_rule_dto::EgressRuleDto;

#[derive(Clone, Debug, PartialEq)]
pub struct AddEgressItemRequest {
    pub accept: Option<Option<bool>>,

    pub rule: EgressRuleDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AddEgressItemRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rule: EgressRuleDto) -> Self {
        Self {
            accept: None,
            rule,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `accept`.
    #[must_use]
    pub fn accept(mut self, accept: impl Into<bool>) -> Self {
        self.accept = Some(Some(accept.into()));
        self
    }

    /// Sends `accept` as `null`, clearing it.
    #[must_use]
    pub fn clear_accept(mut self) -> Self {
        self.accept = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AddEgressItemRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("accept")?;
        let field_1 = fields.required("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            accept: field_0,
            rule: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AddEgressItemRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accept", &self.accept)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AddEgressItemRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AddEgressItemRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
