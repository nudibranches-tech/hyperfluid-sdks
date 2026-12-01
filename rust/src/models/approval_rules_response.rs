// this file is @generated
use super::approval_rule::ApprovalRule;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalRulesResponse {
    pub rules: Vec<ApprovalRule>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalRulesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(rules: Vec<ApprovalRule>) -> Self {
        Self {
            rules,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalRulesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("rules")?;
        let rest = fields.rest()?;
        Ok(Self {
            rules: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalRulesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("rules", &self.rules)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalRulesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalRulesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
