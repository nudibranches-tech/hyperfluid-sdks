// this file is @generated
use super::{
    acknowledgement::Acknowledgement, approval_rule_key::ApprovalRuleKey,
    direct_change_text::DirectChangeText, group_ref::GroupRef, principal_ref::PrincipalRef,
    role_ref::RoleRef,
};

/// One change of access made outside a request.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DirectAccessChangeResponse {
    pub acknowledgement: Option<Acknowledgement>,

    pub actor: Option<PrincipalRef>,

    pub actor_unknown: bool,

    pub attribute_key: Option<String>,

    pub bypassed_rule: Option<ApprovalRuleKey>,

    /// `grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
    /// `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
    /// `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
    /// `guardrail_removed`.
    pub change: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// `allow` or `deny`.
    pub effect: Option<String>,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub group: Option<GroupRef>,

    pub id: uuid::Uuid,

    pub permission_key: Option<String>,

    pub role: Option<RoleRef>,

    pub scope_path: Option<String>,

    pub target: Option<PrincipalRef>,

    pub untrusted_text: DirectChangeText,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DirectAccessChangeResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_unknown: bool,
        change: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        untrusted_text: DirectChangeText,
    ) -> Self {
        Self {
            acknowledgement: None,
            actor: None,
            actor_unknown,
            attribute_key: None,
            bypassed_rule: None,
            change: change.into(),
            created_at,
            effect: None,
            expires_at: None,
            group: None,
            id,
            permission_key: None,
            role: None,
            scope_path: None,
            target: None,
            untrusted_text,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DirectAccessChangeResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("acknowledgement")?;
        let field_1 = fields.optional("actor")?;
        let field_2 = fields.required("actor_unknown")?;
        let field_3 = fields.optional("attribute_key")?;
        let field_4 = fields.optional("bypassed_rule")?;
        let field_5 = fields.required("change")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.optional("effect")?;
        let field_8 = fields.optional("expires_at")?;
        let field_9 = fields.optional("group")?;
        let field_10 = fields.required("id")?;
        let field_11 = fields.optional("permission_key")?;
        let field_12 = fields.optional("role")?;
        let field_13 = fields.optional("scope_path")?;
        let field_14 = fields.optional("target")?;
        let field_15 = fields.required("untrusted_text")?;
        let rest = fields.rest()?;
        Ok(Self {
            acknowledgement: field_0,
            actor: field_1,
            actor_unknown: field_2,
            attribute_key: field_3,
            bypassed_rule: field_4,
            change: field_5,
            created_at: field_6,
            effect: field_7,
            expires_at: field_8,
            group: field_9,
            id: field_10,
            permission_key: field_11,
            role: field_12,
            scope_path: field_13,
            target: field_14,
            untrusted_text: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DirectAccessChangeResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "acknowledgement", &self.acknowledgement)?;
        crate::models::codec::put_some(out, "actor", &self.actor)?;
        out.put("actor_unknown", &self.actor_unknown)?;
        crate::models::codec::put_some(out, "attribute_key", &self.attribute_key)?;
        crate::models::codec::put_some(out, "bypassed_rule", &self.bypassed_rule)?;
        out.put("change", &self.change)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "effect", &self.effect)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "group", &self.group)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "permission_key", &self.permission_key)?;
        crate::models::codec::put_some(out, "role", &self.role)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("untrusted_text", &self.untrusted_text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DirectAccessChangeResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DirectAccessChangeResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
