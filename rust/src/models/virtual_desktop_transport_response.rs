// this file is @generated
use super::{bluewarp_host_state::BluewarpHostState, desktop_transport::DesktopTransport};

/// The transport of a desktop.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopTransportResponse {
    pub bluewarp_allowed: bool,

    /// The install has a usable Bluewarp configuration (whatever the
    /// organization's rule says): the page offers the transport setting only
    /// then (on an install without Bluewarp every desktop runs RDP and the
    /// transport `PUT` answers `DESKTOP_BLUEWARP_UNAVAILABLE`).
    pub bluewarp_available: bool,

    /// The operator's `BluewarpReady` condition is `True`.
    pub bluewarp_ready: bool,

    pub configured: Option<DesktopTransport>,

    pub default: DesktopTransport,

    pub effective: Option<DesktopTransport>,

    pub host_state: Option<BluewarpHostState>,

    /// Its reason while it is not.
    pub not_ready_reason: Option<String>,

    pub pending: Option<DesktopTransport>,

    pub rdp_allowed: bool,

    /// Why (`Override`, `Default`, `NotAllowed`, `BluewarpNotConfigured`).
    pub reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopTransportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bluewarp_allowed: bool,
        bluewarp_available: bool,
        bluewarp_ready: bool,
        default: impl Into<DesktopTransport>,
        rdp_allowed: bool,
    ) -> Self {
        Self {
            bluewarp_allowed,
            bluewarp_available,
            bluewarp_ready,
            configured: None,
            default: default.into(),
            effective: None,
            host_state: None,
            not_ready_reason: None,
            pending: None,
            rdp_allowed,
            reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopTransportResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bluewarp_allowed")?;
        let field_1 = fields.required("bluewarp_available")?;
        let field_2 = fields.required("bluewarp_ready")?;
        let field_3 = fields.optional("configured")?;
        let field_4 = fields.required("default")?;
        let field_5 = fields.optional("effective")?;
        let field_6 = fields.optional("host_state")?;
        let field_7 = fields.optional("not_ready_reason")?;
        let field_8 = fields.optional("pending")?;
        let field_9 = fields.required("rdp_allowed")?;
        let field_10 = fields.optional("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            bluewarp_allowed: field_0,
            bluewarp_available: field_1,
            bluewarp_ready: field_2,
            configured: field_3,
            default: field_4,
            effective: field_5,
            host_state: field_6,
            not_ready_reason: field_7,
            pending: field_8,
            rdp_allowed: field_9,
            reason: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopTransportResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bluewarp_allowed", &self.bluewarp_allowed)?;
        out.put("bluewarp_available", &self.bluewarp_available)?;
        out.put("bluewarp_ready", &self.bluewarp_ready)?;
        crate::models::codec::put_some(out, "configured", &self.configured)?;
        out.put("default", &self.default)?;
        crate::models::codec::put_some(out, "effective", &self.effective)?;
        crate::models::codec::put_some(out, "host_state", &self.host_state)?;
        crate::models::codec::put_some(out, "not_ready_reason", &self.not_ready_reason)?;
        crate::models::codec::put_some(out, "pending", &self.pending)?;
        out.put("rdp_allowed", &self.rdp_allowed)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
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
