// this file is @generated
use super::{
    account_credential::AccountCredential, account_identity_provider::AccountIdentityProvider,
    account_password::AccountPassword,
};

/// The caller's own account in the organization's identity realm.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccountOverview {
    pub created_at: Option<chrono::DateTime<chrono::Utc>>,

    pub email: Option<String>,

    pub first_name: Option<String>,

    /// The organization's enabled identity providers, plus any other the account is linked to.
    pub identity_providers: Vec<AccountIdentityProvider>,

    pub last_name: Option<String>,

    /// The organization requires every member to use an authenticator app.
    pub mfa_required: bool,

    /// Registered authenticator apps (TOTP).
    pub otp_authenticators: Vec<AccountCredential>,

    pub password: Option<AccountPassword>,

    pub username: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccountOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        identity_providers: Vec<AccountIdentityProvider>,
        mfa_required: bool,
        otp_authenticators: Vec<AccountCredential>,
        username: impl Into<String>,
    ) -> Self {
        Self {
            created_at: None,
            email: None,
            first_name: None,
            identity_providers,
            last_name: None,
            mfa_required,
            otp_authenticators,
            password: None,
            username: username.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccountOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.optional("email")?;
        let field_2 = fields.optional("first_name")?;
        let field_3 = fields.required("identity_providers")?;
        let field_4 = fields.optional("last_name")?;
        let field_5 = fields.required("mfa_required")?;
        let field_6 = fields.required("otp_authenticators")?;
        let field_7 = fields.optional("password")?;
        let field_8 = fields.required("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            email: field_1,
            first_name: field_2,
            identity_providers: field_3,
            last_name: field_4,
            mfa_required: field_5,
            otp_authenticators: field_6,
            password: field_7,
            username: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccountOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "email", &self.email)?;
        crate::models::codec::put_some(out, "first_name", &self.first_name)?;
        out.put("identity_providers", &self.identity_providers)?;
        crate::models::codec::put_some(out, "last_name", &self.last_name)?;
        out.put("mfa_required", &self.mfa_required)?;
        out.put("otp_authenticators", &self.otp_authenticators)?;
        crate::models::codec::put_some(out, "password", &self.password)?;
        out.put("username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccountOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccountOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
