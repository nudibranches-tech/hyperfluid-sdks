// this file is @generated
use super::{
    port_forward_end_reason::PortForwardEndReason, port_forward_phase::PortForwardPhase,
    port_forward_principal_kind::PortForwardPrincipalKind,
};

/// Audit payload for one row of a port-forward session (ADR-0062). The actor
/// is the enclosing request's `oauth_id` (the caller's Keycloak subject).
///
/// The bytes relayed are never captured, only counted. `invocation_id` and
/// `user_agent` come from the client and are untrusted: grouping and display
/// only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PortForwardLog {
    pub bytes_from_guest: Option<i64>,

    pub bytes_to_guest: Option<i64>,

    /// The service account's Keycloak client id, for a service account.
    pub client_id: Option<String>,

    pub container_port: i32,

    /// `active` (so far) and `closed`.
    pub duration_seconds: Option<i64>,

    pub end_reason: Option<PortForwardEndReason>,

    pub harbor_slug: String,

    /// The `hfctl` invocation that opened the session (client header).
    pub invocation_id: Option<String>,

    pub phase: PortForwardPhase,

    pub port_name: String,

    pub principal_kind: PortForwardPrincipalKind,

    /// One id per relay process.
    pub relay_boot_id: uuid::Uuid,

    /// The relay pod's name.
    pub relay_replica: String,

    /// `<harbor_slug>/<target_id>`, the target's HRN path, named
    /// `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    /// The service account's console id, for a service account.
    pub service_account_id: Option<uuid::Uuid>,

    /// The server-side session id (UUID v7).
    pub session_id: uuid::Uuid,

    pub target_id: uuid::Uuid,

    /// `virtual_machine` in tranche T1.
    pub target_kind: String,

    pub token_refreshes: Option<i32>,

    /// `opened` only.
    pub user_agent: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PortForwardLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container_port: i32,
        harbor_slug: impl Into<String>,
        phase: impl Into<PortForwardPhase>,
        port_name: impl Into<String>,
        principal_kind: impl Into<PortForwardPrincipalKind>,
        relay_boot_id: uuid::Uuid,
        relay_replica: impl Into<String>,
        resource_id: impl Into<String>,
        session_id: uuid::Uuid,
        target_id: uuid::Uuid,
        target_kind: impl Into<String>,
    ) -> Self {
        Self {
            bytes_from_guest: None,
            bytes_to_guest: None,
            client_id: None,
            container_port,
            duration_seconds: None,
            end_reason: None,
            harbor_slug: harbor_slug.into(),
            invocation_id: None,
            phase: phase.into(),
            port_name: port_name.into(),
            principal_kind: principal_kind.into(),
            relay_boot_id,
            relay_replica: relay_replica.into(),
            resource_id: resource_id.into(),
            service_account_id: None,
            session_id,
            target_id,
            target_kind: target_kind.into(),
            token_refreshes: None,
            user_agent: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PortForwardLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bytes_from_guest")?;
        let field_1 = fields.optional("bytes_to_guest")?;
        let field_2 = fields.optional("client_id")?;
        let field_3 = fields.required("container_port")?;
        let field_4 = fields.optional("duration_seconds")?;
        let field_5 = fields.optional("end_reason")?;
        let field_6 = fields.required("harbor_slug")?;
        let field_7 = fields.optional("invocation_id")?;
        let field_8 = fields.required("phase")?;
        let field_9 = fields.required("port_name")?;
        let field_10 = fields.required("principal_kind")?;
        let field_11 = fields.required("relay_boot_id")?;
        let field_12 = fields.required("relay_replica")?;
        let field_13 = fields.required("resource_id")?;
        let field_14 = fields.optional("service_account_id")?;
        let field_15 = fields.required("session_id")?;
        let field_16 = fields.required("target_id")?;
        let field_17 = fields.required("target_kind")?;
        let field_18 = fields.optional("token_refreshes")?;
        let field_19 = fields.optional("user_agent")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes_from_guest: field_0,
            bytes_to_guest: field_1,
            client_id: field_2,
            container_port: field_3,
            duration_seconds: field_4,
            end_reason: field_5,
            harbor_slug: field_6,
            invocation_id: field_7,
            phase: field_8,
            port_name: field_9,
            principal_kind: field_10,
            relay_boot_id: field_11,
            relay_replica: field_12,
            resource_id: field_13,
            service_account_id: field_14,
            session_id: field_15,
            target_id: field_16,
            target_kind: field_17,
            token_refreshes: field_18,
            user_agent: field_19,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PortForwardLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bytes_from_guest", &self.bytes_from_guest)?;
        crate::models::codec::put_some(out, "bytes_to_guest", &self.bytes_to_guest)?;
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        out.put("container_port", &self.container_port)?;
        crate::models::codec::put_some(out, "duration_seconds", &self.duration_seconds)?;
        crate::models::codec::put_some(out, "end_reason", &self.end_reason)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        crate::models::codec::put_some(out, "invocation_id", &self.invocation_id)?;
        out.put("phase", &self.phase)?;
        out.put("port_name", &self.port_name)?;
        out.put("principal_kind", &self.principal_kind)?;
        out.put("relay_boot_id", &self.relay_boot_id)?;
        out.put("relay_replica", &self.relay_replica)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "service_account_id", &self.service_account_id)?;
        out.put("session_id", &self.session_id)?;
        out.put("target_id", &self.target_id)?;
        out.put("target_kind", &self.target_kind)?;
        crate::models::codec::put_some(out, "token_refreshes", &self.token_refreshes)?;
        crate::models::codec::put_some(out, "user_agent", &self.user_agent)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PortForwardLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PortForwardLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
