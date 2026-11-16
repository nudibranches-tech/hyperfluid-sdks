// this file is @generated
use super::scm_credential_state::ScmCredentialState;

/// What the forge says of a candidate token. Nothing is persisted.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmTokenVerification {
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub login: Option<String>,

    /// The candidate belongs to another forge login than the one last recorded
    /// for the stored secret.
    pub login_changed: bool,

    pub missing_scopes: Vec<String>,

    pub scopes: Option<Vec<String>>,

    pub state: ScmCredentialState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmTokenVerification {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        login_changed: bool,
        missing_scopes: Vec<String>,
        state: impl Into<ScmCredentialState>,
    ) -> Self {
        Self {
            expires_at: None,
            login: None,
            login_changed,
            missing_scopes,
            scopes: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmTokenVerification {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("expires_at")?;
        let field_1 = fields.optional("login")?;
        let field_2 = fields.required("login_changed")?;
        let field_3 = fields.required("missing_scopes")?;
        let field_4 = fields.optional("scopes")?;
        let field_5 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_at: field_0,
            login: field_1,
            login_changed: field_2,
            missing_scopes: field_3,
            scopes: field_4,
            state: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmTokenVerification {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "login", &self.login)?;
        out.put("login_changed", &self.login_changed)?;
        out.put("missing_scopes", &self.missing_scopes)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmTokenVerification {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmTokenVerification {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
