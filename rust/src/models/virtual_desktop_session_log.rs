// this file is @generated
use super::{
    desktop_transport::DesktopTransport, virtual_desktop_end_reason::VirtualDesktopEndReason,
    virtual_desktop_session_phase::VirtualDesktopSessionPhase,
};

/// Audit payload for one step of a virtual desktop session (ADR-0078). The
/// actor is the enclosing request's `oauth_id`, or the console job's identity
/// for the steps it observes.
///
/// It never carries the guest password, a token or what the session shows.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopSessionLog {
    /// The reason the caller gave. `break_glass` only.
    pub break_glass_reason: Option<String>,

    /// The client kind of a Bluewarp session (`web`). Absent on RDP.
    pub client: Option<String>,

    /// The clipboard channel was allowed for this session.
    pub clipboard: bool,

    /// Seconds the session ran. `ended` only.
    pub duration_seconds: Option<i64>,

    pub end_reason: Option<VirtualDesktopEndReason>,

    /// The file-transfer channel was allowed for this session.
    pub file_transfer: bool,

    /// The guest account the session logs in as.
    pub guest_username: String,

    /// The host's own end reason, from its events (`client_closed`,
    /// `lease_expired`, `hard_end`, `terminated`, `taken_over`,
    /// `host_shutdown`). Bluewarp `ended` only.
    pub host_reason: Option<String>,

    pub phase: VirtualDesktopSessionPhase,

    /// The session is recorded. Always `false` in v1: no recorder exists.
    pub recording: bool,

    /// `<harbor slug>/<virtual machine id>`, the VM's HRN path, named
    /// `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    /// The refusal code that revoked the session (a mint refusal code, or
    /// `DESTINATION_MISMATCH`, `UNTRACKED`, `OWNER_NOT_MEMBER`,
    /// `GATEWAY_UNAVAILABLE`, `TRANSPORT_FORBIDDEN`, `IDENTITY_MISMATCH`).
    /// `ended` with `revoked` only.
    pub revoke_check: Option<String>,

    /// The session id (the token's `jti`). Absent for `break_glass`, which is
    /// not a desktop session.
    pub session_id: Option<uuid::Uuid>,

    pub transport: Option<DesktopTransport>,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopSessionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clipboard: bool,
        file_transfer: bool,
        guest_username: impl Into<String>,
        phase: impl Into<VirtualDesktopSessionPhase>,
        recording: bool,
        resource_id: impl Into<String>,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            break_glass_reason: None,
            client: None,
            clipboard,
            duration_seconds: None,
            end_reason: None,
            file_transfer,
            guest_username: guest_username.into(),
            host_reason: None,
            phase: phase.into(),
            recording,
            resource_id: resource_id.into(),
            revoke_check: None,
            session_id: None,
            transport: None,
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopSessionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("break_glass_reason")?;
        let field_1 = fields.optional("client")?;
        let field_2 = fields.required("clipboard")?;
        let field_3 = fields.optional("duration_seconds")?;
        let field_4 = fields.optional("end_reason")?;
        let field_5 = fields.required("file_transfer")?;
        let field_6 = fields.required("guest_username")?;
        let field_7 = fields.optional("host_reason")?;
        let field_8 = fields.required("phase")?;
        let field_9 = fields.required("recording")?;
        let field_10 = fields.required("resource_id")?;
        let field_11 = fields.optional("revoke_check")?;
        let field_12 = fields.optional("session_id")?;
        let field_13 = fields.optional("transport")?;
        let field_14 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            break_glass_reason: field_0,
            client: field_1,
            clipboard: field_2,
            duration_seconds: field_3,
            end_reason: field_4,
            file_transfer: field_5,
            guest_username: field_6,
            host_reason: field_7,
            phase: field_8,
            recording: field_9,
            resource_id: field_10,
            revoke_check: field_11,
            session_id: field_12,
            transport: field_13,
            virtual_machine_id: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopSessionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "break_glass_reason", &self.break_glass_reason)?;
        crate::models::codec::put_some(out, "client", &self.client)?;
        out.put("clipboard", &self.clipboard)?;
        crate::models::codec::put_some(out, "duration_seconds", &self.duration_seconds)?;
        crate::models::codec::put_some(out, "end_reason", &self.end_reason)?;
        out.put("file_transfer", &self.file_transfer)?;
        out.put("guest_username", &self.guest_username)?;
        crate::models::codec::put_some(out, "host_reason", &self.host_reason)?;
        out.put("phase", &self.phase)?;
        out.put("recording", &self.recording)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "revoke_check", &self.revoke_check)?;
        crate::models::codec::put_some(out, "session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "transport", &self.transport)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopSessionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopSessionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
