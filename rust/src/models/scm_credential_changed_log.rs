// this file is @generated
use super::scm_credential_change_action::ScmCredentialChangeAction;

/// Audit payload for a change to a dev workstation's git credential. The actor
/// is the enclosing request's `oauth_id`.
///
/// Never carries a token, a username or a base URL: only the ids of the
/// secrets involved and, when known, the forge logins, which are what a
/// reviewer needs to see that a credential moved to another identity.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScmCredentialChangedLog {
    pub action: ScmCredentialChangeAction,

    /// `rotate` only: how many live workstations of the organization use the
    /// secret. A count, never names.
    pub bound_workstations: Option<i32>,

    pub login_after: Option<String>,

    /// `rotate` only: the login the console last verified for the secret.
    pub login_before: Option<String>,

    /// `replace` only: the secret the workstation was bound to before.
    pub old_secret_id: Option<uuid::Uuid>,

    /// The secret the workstation is bound to after the change (the rotated
    /// secret for `rotate`). Absent for a minted token, which has none.
    pub secret_id: Option<uuid::Uuid>,

    /// The workstation concerned. Absent on `rotate`, which acts on the
    /// secret and so on every workstation bound to it.
    pub workstation_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScmCredentialChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(action: impl Into<ScmCredentialChangeAction>) -> Self {
        Self {
            action: action.into(),
            bound_workstations: None,
            login_after: None,
            login_before: None,
            old_secret_id: None,
            secret_id: None,
            workstation_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScmCredentialChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("bound_workstations")?;
        let field_2 = fields.optional("login_after")?;
        let field_3 = fields.optional("login_before")?;
        let field_4 = fields.optional("old_secret_id")?;
        let field_5 = fields.optional("secret_id")?;
        let field_6 = fields.optional("workstation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            bound_workstations: field_1,
            login_after: field_2,
            login_before: field_3,
            old_secret_id: field_4,
            secret_id: field_5,
            workstation_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScmCredentialChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "bound_workstations", &self.bound_workstations)?;
        crate::models::codec::put_some(out, "login_after", &self.login_after)?;
        crate::models::codec::put_some(out, "login_before", &self.login_before)?;
        crate::models::codec::put_some(out, "old_secret_id", &self.old_secret_id)?;
        crate::models::codec::put_some(out, "secret_id", &self.secret_id)?;
        crate::models::codec::put_some(out, "workstation_id", &self.workstation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScmCredentialChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScmCredentialChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
