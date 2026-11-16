// this file is @generated
use super::{
    scm_credential_check::ScmCredentialCheck, scm_credential_source::ScmCredentialSource,
    scm_credential_state::ScmCredentialState, scm_pod_check::ScmPodCheck,
    scm_secret_scope::ScmSecretScope,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationScmCredentialHealth {
    /// The caller may rotate the token of this secret in place.
    pub can_rotate_in_place: bool,

    /// When the oldest part of this answer was computed.
    pub checked_at: chrono::DateTime<chrono::Utc>,

    pub credential: Option<ScmCredentialCheck>,

    pub pod: Option<ScmPodCheck>,

    /// `github` | `gitlab` | `forgejo`.
    pub provider: String,

    /// The operator applied the last refresh request.
    pub refresh_observed: bool,

    pub refresh_requested_at: Option<chrono::DateTime<chrono::Utc>>,

    /// A category, never a message from the forge, when the last re-mint failed.
    /// The workstation keeps the token it had.
    pub remint_error: Option<String>,

    /// The operator handled the last re-mint request (it may have failed: see
    /// `remint_error`).
    pub remint_observed: bool,

    /// When the last re-mint of a minted token was requested.
    pub remint_requested_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The operator recreated the pod for the last restart request.
    pub restart_observed: bool,

    /// When the last pod restart ("Restart to apply") was requested.
    pub restart_requested_at: Option<chrono::DateTime<chrono::Utc>>,

    pub scm_secret_id: Option<uuid::Uuid>,

    /// Workstations of the organization bound to the secret. A count only,
    /// never names.
    pub secret_bound_workstations: Option<i32>,

    pub secret_name: Option<String>,

    pub secret_scope: Option<ScmSecretScope>,

    pub source: ScmCredentialSource,

    pub state: ScmCredentialState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationScmCredentialHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_rotate_in_place: bool,
        checked_at: chrono::DateTime<chrono::Utc>,
        provider: impl Into<String>,
        refresh_observed: bool,
        remint_observed: bool,
        restart_observed: bool,
        source: impl Into<ScmCredentialSource>,
        state: impl Into<ScmCredentialState>,
    ) -> Self {
        Self {
            can_rotate_in_place,
            checked_at,
            credential: None,
            pod: None,
            provider: provider.into(),
            refresh_observed,
            refresh_requested_at: None,
            remint_error: None,
            remint_observed,
            remint_requested_at: None,
            restart_observed,
            restart_requested_at: None,
            scm_secret_id: None,
            secret_bound_workstations: None,
            secret_name: None,
            secret_scope: None,
            source: source.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationScmCredentialHealth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_rotate_in_place")?;
        let field_1 = fields.required("checked_at")?;
        let field_2 = fields.optional("credential")?;
        let field_3 = fields.optional("pod")?;
        let field_4 = fields.required("provider")?;
        let field_5 = fields.required("refresh_observed")?;
        let field_6 = fields.optional("refresh_requested_at")?;
        let field_7 = fields.optional("remint_error")?;
        let field_8 = fields.required("remint_observed")?;
        let field_9 = fields.optional("remint_requested_at")?;
        let field_10 = fields.required("restart_observed")?;
        let field_11 = fields.optional("restart_requested_at")?;
        let field_12 = fields.optional("scm_secret_id")?;
        let field_13 = fields.optional("secret_bound_workstations")?;
        let field_14 = fields.optional("secret_name")?;
        let field_15 = fields.optional("secret_scope")?;
        let field_16 = fields.required("source")?;
        let field_17 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_rotate_in_place: field_0,
            checked_at: field_1,
            credential: field_2,
            pod: field_3,
            provider: field_4,
            refresh_observed: field_5,
            refresh_requested_at: field_6,
            remint_error: field_7,
            remint_observed: field_8,
            remint_requested_at: field_9,
            restart_observed: field_10,
            restart_requested_at: field_11,
            scm_secret_id: field_12,
            secret_bound_workstations: field_13,
            secret_name: field_14,
            secret_scope: field_15,
            source: field_16,
            state: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationScmCredentialHealth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_rotate_in_place", &self.can_rotate_in_place)?;
        out.put("checked_at", &self.checked_at)?;
        crate::models::codec::put_some(out, "credential", &self.credential)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        out.put("provider", &self.provider)?;
        out.put("refresh_observed", &self.refresh_observed)?;
        crate::models::codec::put_some(out, "refresh_requested_at", &self.refresh_requested_at)?;
        crate::models::codec::put_some(out, "remint_error", &self.remint_error)?;
        out.put("remint_observed", &self.remint_observed)?;
        crate::models::codec::put_some(out, "remint_requested_at", &self.remint_requested_at)?;
        out.put("restart_observed", &self.restart_observed)?;
        crate::models::codec::put_some(out, "restart_requested_at", &self.restart_requested_at)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        crate::models::codec::put_some(
            out,
            "secret_bound_workstations",
            &self.secret_bound_workstations,
        )?;
        crate::models::codec::put_some(out, "secret_name", &self.secret_name)?;
        crate::models::codec::put_some(out, "secret_scope", &self.secret_scope)?;
        out.put("source", &self.source)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationScmCredentialHealth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationScmCredentialHealth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
