// this file is @generated

/// Access was granted directly, without a request, where the organization's
/// rule for it requires two approvers. The change stands; this is the record
/// that the rule was stepped around.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DirectAccessChangeBypassedRuleLog {
    /// `users.id` of the person who made the change; absent for a service account.
    pub actor_user_id: Option<uuid::Uuid>,

    pub grant_id: Option<uuid::Uuid>,

    pub organization_id: uuid::Uuid,

    pub permission_id: Option<uuid::Uuid>,

    pub required_approvals: i32,

    pub role_id: Option<uuid::Uuid>,

    pub rule_key: String,

    /// The change passed because no request for it could ever be decided: the
    /// organization had too few eligible approvers besides the actor. Absent when the organization lets such
    /// changes through and reports them (`allow_and_report`).
    pub rule_unsatisfiable: Option<bool>,

    pub scope_path: Option<String>,

    pub target_principal_id: uuid::Uuid,

    pub target_principal_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectAccessChangeBypassedRuleLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        organization_id: uuid::Uuid,
        required_approvals: i32,
        rule_key: impl Into<String>,
        target_principal_id: uuid::Uuid,
        target_principal_type: impl Into<String>,
    ) -> Self {
        Self {
            actor_user_id: None,
            grant_id: None,
            organization_id,
            permission_id: None,
            required_approvals,
            role_id: None,
            rule_key: rule_key.into(),
            rule_unsatisfiable: None,
            scope_path: None,
            target_principal_id,
            target_principal_type: target_principal_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectAccessChangeBypassedRuleLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor_user_id")?;
        let field_1 = fields.optional("grant_id")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.optional("permission_id")?;
        let field_4 = fields.required("required_approvals")?;
        let field_5 = fields.optional("role_id")?;
        let field_6 = fields.required("rule_key")?;
        let field_7 = fields.optional("rule_unsatisfiable")?;
        let field_8 = fields.optional("scope_path")?;
        let field_9 = fields.required("target_principal_id")?;
        let field_10 = fields.required("target_principal_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_user_id: field_0,
            grant_id: field_1,
            organization_id: field_2,
            permission_id: field_3,
            required_approvals: field_4,
            role_id: field_5,
            rule_key: field_6,
            rule_unsatisfiable: field_7,
            scope_path: field_8,
            target_principal_id: field_9,
            target_principal_type: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectAccessChangeBypassedRuleLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor_user_id", &self.actor_user_id)?;
        crate::models::codec::put_some(out, "grant_id", &self.grant_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "permission_id", &self.permission_id)?;
        out.put("required_approvals", &self.required_approvals)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        out.put("rule_key", &self.rule_key)?;
        crate::models::codec::put_some(out, "rule_unsatisfiable", &self.rule_unsatisfiable)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        out.put("target_principal_id", &self.target_principal_id)?;
        out.put("target_principal_type", &self.target_principal_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectAccessChangeBypassedRuleLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectAccessChangeBypassedRuleLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
