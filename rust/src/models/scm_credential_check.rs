// this file is @generated
use super::{scm_credential_state::ScmCredentialState, scm_repository_access::ScmRepositoryAccess};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmCredentialCheck {
    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The forge's HTTP status, when it answered.
    pub http_status: Option<i32>,

    pub login: Option<String>,

    pub missing_scopes: Vec<String>,

    pub repositories: Vec<ScmRepositoryAccess>,

    pub scopes: Option<Vec<String>>,

    /// GitHub says the token must be authorised for the organisation's SSO.
    pub sso_required: bool,

    pub state: ScmCredentialState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmCredentialCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        missing_scopes: Vec<String>,
        repositories: Vec<ScmRepositoryAccess>,
        sso_required: bool,
        state: impl Into<ScmCredentialState>,
    ) -> Self {
        Self {
            expires_at: None,
            http_status: None,
            login: None,
            missing_scopes,
            repositories,
            scopes: None,
            sso_required,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmCredentialCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("expires_at")?;
        let field_1 = fields.optional("http_status")?;
        let field_2 = fields.optional("login")?;
        let field_3 = fields.required("missing_scopes")?;
        let field_4 = fields.required("repositories")?;
        let field_5 = fields.optional("scopes")?;
        let field_6 = fields.required("sso_required")?;
        let field_7 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            expires_at: field_0,
            http_status: field_1,
            login: field_2,
            missing_scopes: field_3,
            repositories: field_4,
            scopes: field_5,
            sso_required: field_6,
            state: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmCredentialCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        crate::models::codec::put_some(out, "http_status", &self.http_status)?;
        crate::models::codec::put_some(out, "login", &self.login)?;
        out.put("missing_scopes", &self.missing_scopes)?;
        out.put("repositories", &self.repositories)?;
        crate::models::codec::put_some(out, "scopes", &self.scopes)?;
        out.put("sso_required", &self.sso_required)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmCredentialCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmCredentialCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
