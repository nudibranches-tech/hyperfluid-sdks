// this file is @generated
use super::{
    access_origin::AccessOrigin, access_through::AccessThrough, group_ref::GroupRef,
    principal_ref::PrincipalRef, role_ref::RoleRef,
};

/// One source of a principal's access.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessLine {
    /// The caller can give this access back (a request wrote it and they hold it).
    pub can_relinquish: bool,

    /// The caller can ask for more time on this access.
    pub can_renew: bool,

    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    /// When the access ends; `None` lasts until revoked.
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The grant row; `None` for an organization role, which is not a grant.
    pub grant_id: Option<uuid::Uuid>,

    pub group: Option<GroupRef>,

    pub origin: AccessOrigin,

    /// The permission key, for a direct grant.
    pub permission_key: Option<String>,

    pub principal: PrincipalRef,

    /// The resource a grant is pinned to.
    pub resource_uuid: Option<uuid::Uuid>,

    pub role: Option<RoleRef>,

    /// `None` is organization-wide.
    pub scope_path: Option<String>,

    pub through: AccessThrough,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_relinquish: bool,
        can_renew: bool,
        origin: impl Into<AccessOrigin>,
        principal: PrincipalRef,
        through: impl Into<AccessThrough>,
    ) -> Self {
        Self {
            can_relinquish,
            can_renew,
            created_at: None,
            expires_at: None,
            grant_id: None,
            group: None,
            origin: origin.into(),
            permission_key: None,
            principal,
            resource_uuid: None,
            role: None,
            scope_path: None,
            through: through.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_relinquish")?;
        let field_1 = fields.required("can_renew")?;
        let field_2 = fields.optional("created_at")?;
        let field_3 = fields.optional("expires_at")?;
        let field_4 = fields.optional("grant_id")?;
        let field_5 = fields.optional("group")?;
        let field_6 = fields.required("origin")?;
        let field_7 = fields.optional("permission_key")?;
        let field_8 = fields.required("principal")?;
        let field_9 = fields.optional("resource_uuid")?;
        let field_10 = fields.optional("role")?;
        let field_11 = fields.optional("scope_path")?;
        let field_12 = fields.required("through")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_relinquish: field_0,
            can_renew: field_1,
            created_at: field_2,
            expires_at: field_3,
            grant_id: field_4,
            group: field_5,
            origin: field_6,
            permission_key: field_7,
            principal: field_8,
            resource_uuid: field_9,
            role: field_10,
            scope_path: field_11,
            through: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_relinquish", &self.can_relinquish)?;
        out.put("can_renew", &self.can_renew)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "grant_id", &self.grant_id)?;
        crate::models::codec::put_some(out, "group", &self.group)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "permission_key", &self.permission_key)?;
        out.put("principal", &self.principal)?;
        crate::models::codec::put_some(out, "resource_uuid", &self.resource_uuid)?;
        crate::models::codec::put_some(out, "role", &self.role)?;
        crate::models::codec::put_some(out, "scope_path", &self.scope_path)?;
        out.put("through", &self.through)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
