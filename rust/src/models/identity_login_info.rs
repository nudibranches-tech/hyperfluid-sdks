// this file is @generated
use super::{
    identity_login_endpoint::IdentityLoginEndpoint, identity_login_level::IdentityLoginLevel,
    identity_login_unavailable_reason::IdentityLoginUnavailableReason,
    identity_role_state::IdentityRoleState, temporary_password_info::TemporaryPasswordInfo,
};

/// Signing in to one database with the organization account, for the caller.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IdentityLoginInfo {
    /// The organization's `managed_postgresql_identity_login` security rule.
    pub allowed_by_rule: bool,

    /// Whether the database can offer it: `false` comes with a reason.
    pub available: bool,

    /// The certificate authority of the server, to verify it with.
    pub ca_pem: Option<String>,

    /// A libpq connection string for the caller, once the role is ready. It
    /// holds no secret, and expects `ca_pem` in the file `sslrootcert` names.
    /// Absent while a temporary password is in force.
    pub conninfo: Option<String>,

    pub database: String,

    /// Whether the database asks for it (`identity_login` on the database).
    pub enabled: bool,

    pub endpoints: Vec<IdentityLoginEndpoint>,

    pub level: Option<IdentityLoginLevel>,

    pub oauth_client_id: String,

    pub oauth_issuer: String,

    pub oauth_scope: String,

    /// The servers do not take the sign-in yet: the platform checks its
    /// validator, or they restart with it.
    pub preparing: bool,

    /// The database was not brought in line for some minutes: an access taken
    /// away meanwhile may still be open in connections already made.
    pub revocation_stale: bool,

    /// The caller's database role, once enrolled.
    pub role_name: Option<String>,

    pub role_state: IdentityRoleState,

    pub temporary_password: TemporaryPasswordInfo,

    pub unavailable_reason: Option<IdentityLoginUnavailableReason>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IdentityLoginInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowed_by_rule: bool,
        available: bool,
        database: impl Into<String>,
        enabled: bool,
        endpoints: Vec<IdentityLoginEndpoint>,
        oauth_client_id: impl Into<String>,
        oauth_issuer: impl Into<String>,
        oauth_scope: impl Into<String>,
        preparing: bool,
        revocation_stale: bool,
        role_state: impl Into<IdentityRoleState>,
        temporary_password: TemporaryPasswordInfo,
    ) -> Self {
        Self {
            allowed_by_rule,
            available,
            ca_pem: None,
            conninfo: None,
            database: database.into(),
            enabled,
            endpoints,
            level: None,
            oauth_client_id: oauth_client_id.into(),
            oauth_issuer: oauth_issuer.into(),
            oauth_scope: oauth_scope.into(),
            preparing,
            revocation_stale,
            role_name: None,
            role_state: role_state.into(),
            temporary_password,
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IdentityLoginInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowed_by_rule")?;
        let field_1 = fields.required("available")?;
        let field_2 = fields.optional("ca_pem")?;
        let field_3 = fields.optional("conninfo")?;
        let field_4 = fields.required("database")?;
        let field_5 = fields.required("enabled")?;
        let field_6 = fields.required("endpoints")?;
        let field_7 = fields.optional("level")?;
        let field_8 = fields.required("oauth_client_id")?;
        let field_9 = fields.required("oauth_issuer")?;
        let field_10 = fields.required("oauth_scope")?;
        let field_11 = fields.required("preparing")?;
        let field_12 = fields.required("revocation_stale")?;
        let field_13 = fields.optional("role_name")?;
        let field_14 = fields.required("role_state")?;
        let field_15 = fields.required("temporary_password")?;
        let field_16 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_by_rule: field_0,
            available: field_1,
            ca_pem: field_2,
            conninfo: field_3,
            database: field_4,
            enabled: field_5,
            endpoints: field_6,
            level: field_7,
            oauth_client_id: field_8,
            oauth_issuer: field_9,
            oauth_scope: field_10,
            preparing: field_11,
            revocation_stale: field_12,
            role_name: field_13,
            role_state: field_14,
            temporary_password: field_15,
            unavailable_reason: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IdentityLoginInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowed_by_rule", &self.allowed_by_rule)?;
        out.put("available", &self.available)?;
        crate::models::codec::put_some(out, "ca_pem", &self.ca_pem)?;
        crate::models::codec::put_some(out, "conninfo", &self.conninfo)?;
        out.put("database", &self.database)?;
        out.put("enabled", &self.enabled)?;
        out.put("endpoints", &self.endpoints)?;
        crate::models::codec::put_some(out, "level", &self.level)?;
        out.put("oauth_client_id", &self.oauth_client_id)?;
        out.put("oauth_issuer", &self.oauth_issuer)?;
        out.put("oauth_scope", &self.oauth_scope)?;
        out.put("preparing", &self.preparing)?;
        out.put("revocation_stale", &self.revocation_stale)?;
        crate::models::codec::put_some(out, "role_name", &self.role_name)?;
        out.put("role_state", &self.role_state)?;
        out.put("temporary_password", &self.temporary_password)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IdentityLoginInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IdentityLoginInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
