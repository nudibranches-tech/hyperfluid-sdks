// this file is @generated

/// An organization's approver count for one rule key changed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApprovalRuleChangedLog {
    pub organization_id: uuid::Uuid,

    pub previous_required_approvals: i32,

    /// The `approval_rule_change` request that carried the change.
    pub request_id: uuid::Uuid,

    pub required_approvals: i32,

    pub rule_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApprovalRuleChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_id: uuid::Uuid,
        previous_required_approvals: i32,
        request_id: uuid::Uuid,
        required_approvals: i32,
        rule_key: impl Into<String>,
    ) -> Self {
        Self {
            organization_id,
            previous_required_approvals,
            request_id,
            required_approvals,
            rule_key: rule_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApprovalRuleChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("organization_id")?;
        let field_1 = fields.required("previous_required_approvals")?;
        let field_2 = fields.required("request_id")?;
        let field_3 = fields.required("required_approvals")?;
        let field_4 = fields.required("rule_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            organization_id: field_0,
            previous_required_approvals: field_1,
            request_id: field_2,
            required_approvals: field_3,
            rule_key: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApprovalRuleChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("organization_id", &self.organization_id)?;
        out.put(
            "previous_required_approvals",
            &self.previous_required_approvals,
        )?;
        out.put("request_id", &self.request_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        out.put("rule_key", &self.rule_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApprovalRuleChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApprovalRuleChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
