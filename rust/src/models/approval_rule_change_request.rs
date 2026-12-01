// this file is @generated
use super::approval_rule_key::ApprovalRuleKey;

#[derive(Clone, Debug, PartialEq)]
pub struct ApprovalRuleChangeRequest {
    pub key: ApprovalRuleKey,

    /// The new number of approvers, 1 or 2.
    pub required_approvals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalRuleChangeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<ApprovalRuleKey>, required_approvals: i32) -> Self {
        Self {
            key: key.into(),
            required_approvals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalRuleChangeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("required_approvals")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            required_approvals: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalRuleChangeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalRuleChangeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalRuleChangeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
