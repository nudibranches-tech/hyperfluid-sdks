// this file is @generated
use super::{
    branding_spec::BrandingSpec, mfa_spec::MfaSpec, organizations_spec::OrganizationsSpec,
    password_policy_spec::PasswordPolicySpec, pool_connection_spec::PoolConnectionSpec,
    sign_up_spec::SignUpSpec, token_lifetimes_spec::TokenLifetimesSpec,
};

#[derive(Clone, Debug, PartialEq)]
pub struct UserPoolSpec {
    pub branding: Option<BrandingSpec>,

    /// Pool-wide sign-in methods besides email and password.
    pub connections: Option<Vec<PoolConnectionSpec>>,

    /// A domain the organization proved with a `DomainVerification`, serving
    /// the pool instead of an allocated platform host. Absent = platform host.
    pub custom_domain: Option<String>,

    /// Name shown on the sign-in pages and in emails.
    pub display_name: String,

    pub mfa: Option<MfaSpec>,

    pub organizations: Option<OrganizationsSpec>,

    /// Passkey sign-in. Absent = platform default.
    pub passkeys: Option<bool>,

    pub password_policy: Option<PasswordPolicySpec>,

    pub sign_up: Option<SignUpSpec>,

    pub token_lifetimes: Option<TokenLifetimesSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(display_name: impl Into<String>) -> Self {
        Self {
            branding: None,
            connections: None,
            custom_domain: None,
            display_name: display_name.into(),
            mfa: None,
            organizations: None,
            passkeys: None,
            password_policy: None,
            sign_up: None,
            token_lifetimes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `branding`.
    #[must_use]
    pub fn branding(mut self, branding: impl Into<BrandingSpec>) -> Self {
        self.branding = Some(branding.into());
        self
    }

    /// Sets `connections`.
    #[must_use]
    pub fn connections(mut self, connections: impl Into<Vec<PoolConnectionSpec>>) -> Self {
        self.connections = Some(connections.into());
        self
    }

    /// Sets `custom_domain`.
    #[must_use]
    pub fn custom_domain(mut self, custom_domain: impl Into<String>) -> Self {
        self.custom_domain = Some(custom_domain.into());
        self
    }

    /// Sets `mfa`.
    #[must_use]
    pub fn mfa(mut self, mfa: impl Into<MfaSpec>) -> Self {
        self.mfa = Some(mfa.into());
        self
    }

    /// Sets `organizations`.
    #[must_use]
    pub fn organizations(mut self, organizations: impl Into<OrganizationsSpec>) -> Self {
        self.organizations = Some(organizations.into());
        self
    }

    /// Sets `passkeys`.
    #[must_use]
    pub fn passkeys(mut self, passkeys: impl Into<bool>) -> Self {
        self.passkeys = Some(passkeys.into());
        self
    }

    /// Sets `password_policy`.
    #[must_use]
    pub fn password_policy(mut self, password_policy: impl Into<PasswordPolicySpec>) -> Self {
        self.password_policy = Some(password_policy.into());
        self
    }

    /// Sets `sign_up`.
    #[must_use]
    pub fn sign_up(mut self, sign_up: impl Into<SignUpSpec>) -> Self {
        self.sign_up = Some(sign_up.into());
        self
    }

    /// Sets `token_lifetimes`.
    #[must_use]
    pub fn token_lifetimes(mut self, token_lifetimes: impl Into<TokenLifetimesSpec>) -> Self {
        self.token_lifetimes = Some(token_lifetimes.into());
        self
    }
}

impl crate::models::codec::Decode for UserPoolSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("branding")?;
        let field_1 = fields.optional("connections")?;
        let field_2 = fields.optional("customDomain")?;
        let field_3 = fields.required("displayName")?;
        let field_4 = fields.optional("mfa")?;
        let field_5 = fields.optional("organizations")?;
        let field_6 = fields.optional("passkeys")?;
        let field_7 = fields.optional("passwordPolicy")?;
        let field_8 = fields.optional("signUp")?;
        let field_9 = fields.optional("tokenLifetimes")?;
        let rest = fields.rest()?;
        Ok(Self {
            branding: field_0,
            connections: field_1,
            custom_domain: field_2,
            display_name: field_3,
            mfa: field_4,
            organizations: field_5,
            passkeys: field_6,
            password_policy: field_7,
            sign_up: field_8,
            token_lifetimes: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "branding", &self.branding)?;
        crate::models::codec::put_some(out, "connections", &self.connections)?;
        crate::models::codec::put_some(out, "customDomain", &self.custom_domain)?;
        out.put("displayName", &self.display_name)?;
        crate::models::codec::put_some(out, "mfa", &self.mfa)?;
        crate::models::codec::put_some(out, "organizations", &self.organizations)?;
        crate::models::codec::put_some(out, "passkeys", &self.passkeys)?;
        crate::models::codec::put_some(out, "passwordPolicy", &self.password_policy)?;
        crate::models::codec::put_some(out, "signUp", &self.sign_up)?;
        crate::models::codec::put_some(out, "tokenLifetimes", &self.token_lifetimes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
