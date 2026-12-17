// this file is @generated
use super::{bluewarp_host_state::BluewarpHostState, desktop_transport::DesktopTransport};

/// The transport of a desktop.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopTransportResponse {
    /// The operator's `DesktopReady` is `True`: a Bluewarp session can reach
    /// the desktop.
    pub bluewarp_ready: bool,

    pub effective: Option<DesktopTransport>,

    pub host_state: Option<BluewarpHostState>,

    /// Its reason while it is not.
    pub not_ready_reason: Option<String>,

    /// The running desktop started on RDP: nothing reaches it until it is
    /// restarted, which brings it up on Bluewarp with its disk.
    pub restart_required: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopTransportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(bluewarp_ready: bool, restart_required: bool) -> Self {
        Self {
            bluewarp_ready,
            effective: None,
            host_state: None,
            not_ready_reason: None,
            restart_required,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopTransportResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bluewarp_ready")?;
        let field_1 = fields.optional("effective")?;
        let field_2 = fields.optional("host_state")?;
        let field_3 = fields.optional("not_ready_reason")?;
        let field_4 = fields.required("restart_required")?;
        let rest = fields.rest()?;
        Ok(Self {
            bluewarp_ready: field_0,
            effective: field_1,
            host_state: field_2,
            not_ready_reason: field_3,
            restart_required: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopTransportResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bluewarp_ready", &self.bluewarp_ready)?;
        crate::models::codec::put_some(out, "effective", &self.effective)?;
        crate::models::codec::put_some(out, "host_state", &self.host_state)?;
        crate::models::codec::put_some(out, "not_ready_reason", &self.not_ready_reason)?;
        out.put("restart_required", &self.restart_required)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopTransportResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopTransportResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
