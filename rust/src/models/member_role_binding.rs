// this file is @generated
use super::{member_role_group::MemberRoleGroup, member_role_scope::MemberRoleScope};

/// One role binding of a member of an organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MemberRoleBinding {
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who wrote it: `user:<id>`, `service_account:<id>`, `request:<id>` or
    /// `system`; `None` when unknown.
    pub created_by: Option<String>,

    /// When the binding ends; `None` lasts until revoked.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The grant row; `None` for a `user_roles` membership that has no grant.
    pub grant_id: Option<uuid::Uuid>,

    pub group: Option<MemberRoleGroup>,

    /// The invitation that gave the binding, when one did.
    pub invitation_id: Option<uuid::Uuid>,

    pub role_id: uuid::Uuid,

    pub role_is_system: bool,

    pub role_name: String,

    pub scope: MemberRoleScope,

    /// `user_role` (an organization-wide role, with its mirror grant),
    /// `role_binding` (a role bound to the user at a scope) or
    /// `group_role_binding` (a role bound to a group the user belongs to).
    pub source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MemberRoleBinding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        role_id: uuid::Uuid,
        role_is_system: bool,
        role_name: impl Into<String>,
        scope: impl Into<MemberRoleScope>,
        source: impl Into<String>,
    ) -> Self {
        Self {
            created_at: None,
            created_by: None,
            expires_at: None,
            grant_id: None,
            group: None,
            invitation_id: None,
            role_id,
            role_is_system,
            role_name: role_name.into(),
            scope: scope.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MemberRoleBinding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.optional("created_by")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.optional("grant_id")?;
        let field_4 = fields.optional("group")?;
        let field_5 = fields.optional("invitation_id")?;
        let field_6 = fields.required("role_id")?;
        let field_7 = fields.required("role_is_system")?;
        let field_8 = fields.required("role_name")?;
        let field_9 = fields.required("scope")?;
        let field_10 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            expires_at: field_2,
            grant_id: field_3,
            group: field_4,
            invitation_id: field_5,
            role_id: field_6,
            role_is_system: field_7,
            role_name: field_8,
            scope: field_9,
            source: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MemberRoleBinding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "grant_id", &self.grant_id)?;
        crate::models::codec::put_some(out, "group", &self.group)?;
        crate::models::codec::put_some(out, "invitation_id", &self.invitation_id)?;
        out.put("role_id", &self.role_id)?;
        out.put("role_is_system", &self.role_is_system)?;
        out.put("role_name", &self.role_name)?;
        out.put("scope", &self.scope)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MemberRoleBinding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MemberRoleBinding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
