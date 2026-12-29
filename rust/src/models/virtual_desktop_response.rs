// this file is @generated
use super::virtual_desktop_transport_response::VirtualDesktopTransportResponse;

/// One of the caller's desktops.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopResponse {
    /// The desktop was created asking for the clipboard. It does not say what a
    /// session gets: see `clipboard_opted_out`.
    pub clipboard: bool,

    /// The clipboard is off on this desktop for good, whatever its
    /// organization allows. `false`: the desktop follows its
    /// organization's channel rule.
    pub clipboard_opted_out: Option<bool>,

    /// The same for file transfer; see `file_transfer_opted_out`.
    pub file_transfer: bool,

    /// File transfer and the shared folder are off on this desktop for good,
    /// whatever its organization allows.
    pub file_transfer_opted_out: Option<bool>,

    pub guest_username: String,

    pub harbor_id: uuid::Uuid,

    pub name: String,

    /// Why not: the reason of that condition, or on Bluewarp `HostStarting`,
    /// `CodecLoading`, `CodecUnavailable`, `SessionStarting`, `SessionFailed`.
    pub not_ready_reason: Option<String>,

    /// Sessions open now.
    pub open_sessions: i32,

    /// The VM's phase, as the platform last reported it.
    pub phase: Option<String>,

    /// Whether a Bluewarp session can be opened now: the
    /// platform's readiness verdict, and a host that answers with its
    /// encoder and the owner's session running.
    pub ready: bool,

    pub transport: VirtualDesktopTransportResponse,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clipboard: bool,
        file_transfer: bool,
        guest_username: impl Into<String>,
        harbor_id: uuid::Uuid,
        name: impl Into<String>,
        open_sessions: i32,
        ready: bool,
        transport: VirtualDesktopTransportResponse,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            clipboard,
            clipboard_opted_out: None,
            file_transfer,
            file_transfer_opted_out: None,
            guest_username: guest_username.into(),
            harbor_id,
            name: name.into(),
            not_ready_reason: None,
            open_sessions,
            phase: None,
            ready,
            transport,
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clipboard")?;
        let field_1 = fields.optional("clipboard_opted_out")?;
        let field_2 = fields.required("file_transfer")?;
        let field_3 = fields.optional("file_transfer_opted_out")?;
        let field_4 = fields.required("guest_username")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.optional("not_ready_reason")?;
        let field_8 = fields.required("open_sessions")?;
        let field_9 = fields.optional("phase")?;
        let field_10 = fields.required("ready")?;
        let field_11 = fields.required("transport")?;
        let field_12 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            clipboard_opted_out: field_1,
            file_transfer: field_2,
            file_transfer_opted_out: field_3,
            guest_username: field_4,
            harbor_id: field_5,
            name: field_6,
            not_ready_reason: field_7,
            open_sessions: field_8,
            phase: field_9,
            ready: field_10,
            transport: field_11,
            virtual_machine_id: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clipboard", &self.clipboard)?;
        crate::models::codec::put_some(out, "clipboard_opted_out", &self.clipboard_opted_out)?;
        out.put("file_transfer", &self.file_transfer)?;
        crate::models::codec::put_some(
            out,
            "file_transfer_opted_out",
            &self.file_transfer_opted_out,
        )?;
        out.put("guest_username", &self.guest_username)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "not_ready_reason", &self.not_ready_reason)?;
        out.put("open_sessions", &self.open_sessions)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("ready", &self.ready)?;
        out.put("transport", &self.transport)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
