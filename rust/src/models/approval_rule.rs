// this file is @generated
use super::approval_rule_key::ApprovalRuleKey;

/// A rule as an organization sees it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalRule {
    /// No row is stored for the key: the built-in count applies.
    pub is_default: bool,

    pub key: ApprovalRuleKey,

    pub required_approvals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalRule {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(is_default: bool, key: impl Into<ApprovalRuleKey>, required_approvals: i32) -> Self {
        Self {
            is_default,
            key: key.into(),
            required_approvals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalRule {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("is_default")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("required_approvals")?;
        let rest = fields.rest()?;
        Ok(Self {
            is_default: field_0,
            key: field_1,
            required_approvals: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalRule {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("is_default", &self.is_default)?;
        out.put("key", &self.key)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalRule {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalRule {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
