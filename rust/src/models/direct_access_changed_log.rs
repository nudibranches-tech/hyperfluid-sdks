// this file is @generated

/// Access was changed outside an access request:
/// one record per change, whether or not it stepped around a two-approver rule
/// (`DirectAccessChangeBypassedRuleLog` says that). Grants, revocations, role
/// bindings, group members, role edits, invitation roles, attribute writes and
/// guardrail removals all land here, so a change made without a request leaves
/// the same kind of evidence as one made with it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DirectAccessChangedLog {
    /// `user:<id>` or `service_account:<id>`; absent for a change of the platform.
    pub actor: Option<String>,

    /// For `attribute_set`: the attribute that was written, or `*` for a whole set.
    pub attribute_key: Option<String>,

    /// What changed: `grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
    /// `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
    /// `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
    /// `guardrail_removed`.
    pub change: String,

    /// `allow` or `deny`.
    pub effect: Option<String>,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub grant_id: Option<uuid::Uuid>,

    pub group_id: Option<uuid::Uuid>,

    pub organization_id: uuid::Uuid,

    pub permission_id: Option<uuid::Uuid>,

    pub reason: Option<String>,

    pub role_id: Option<uuid::Uuid>,

    /// The change passed a two-approver rule nobody could satisfy.
    pub rule_unsatisfiable: Option<bool>,

    pub scope_path: Option<String>,

    pub target_principal_id: Option<uuid::Uuid>,

    pub target_principal_type: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectAccessChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change: impl Into<String>, organization_id: uuid::Uuid) -> Self {
        Self {
            actor: None,
            attribute_key: None,
            change: change.into(),
            effect: None,
            expires_at: None,
            grant_id: None,
            group_id: None,
            organization_id,
            permission_id: None,
            reason: None,
            role_id: None,
            rule_unsatisfiable: None,
            scope_path: None,
            target_principal_id: None,
            target_principal_type: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectAccessChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("actor")?;
        let field_1 = fields.optional("attribute_key")?;
        let field_2 = fields.required("change")?;
        let field_3 = fields.optional("effect")?;
        let field_4 = fields.optional("expires_at")?;
        let field_5 = fields.optional("grant_id")?;
        let field_6 = fields.optional("group_id")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.optional("permission_id")?;
        let field_9 = fields.optional("reason")?;
        let field_10 = fields.optional("role_id")?;
        let field_11 = fields.optional("rule_unsatisfiable")?;
        let field_12 = fields.optional("scope_path")?;
        let field_13 = fields.optional("target_principal_id")?;
        let field_14 = fields.optional("target_principal_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            attribute_key: field_1,
            change: field_2,
            effect: field_3,
            expires_at: field_4,
            grant_id: field_5,
            group_id: field_6,
            organization_id: field_7,
            permission_id: field_8,
            reason: field_9,
            role_id: field_10,
            rule_unsatisfiable: field_11,
            scope_path: field_12,
            target_principal_id: field_13,
            target_principal_type: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectAccessChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "actor", &self.actor)?;
        crate::models::codec::put_some(out, "attribute_key", &self.attribute_key)?;
        out.put("change", &self.change)?;
        crate::models::codec::put_some(out, "effect", &self.effect)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "grant_id", &self.grant_id)?;
        crate::models::codec::put_some(out, "group_id", &self.group_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "permission_id", &self.permission_id)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "role_id", &self.role_id)?;
        crate::models::codec::put_some(out, "rule_unsatisfiable", &self.rule_unsatisfiable)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::put_some(out, "target_principal_id", &self.target_principal_id)?;
        crate::models::codec::put_some(out, "target_principal_type", &self.target_principal_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectAccessChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectAccessChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
