// this file is @generated
use super::desktop_transport::DesktopTransport;

/// The body of `PUT …/virtual-machines/{instance_id}/desktop-transport`.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetVirtualDesktopTransportBody {
    /// Required, 1 to 500 characters, when the caller is not the owner
    /// (break-glass).
    pub reason: Option<Option<String>>,

    pub transport: Option<Option<DesktopTransport>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetVirtualDesktopTransportBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            reason: None,
            transport: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `reason`.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(Some(reason.into()));
        self
    }

    /// Sends `reason` as `null`, clearing it.
    #[must_use]
    pub fn clear_reason(mut self) -> Self {
        self.reason = Some(None);
        self
    }

    /// Sets `transport`.
    #[must_use]
    pub fn transport(mut self, transport: impl Into<DesktopTransport>) -> Self {
        self.transport = Some(Some(transport.into()));
        self
    }

    /// Sends `transport` as `null`, clearing it.
    #[must_use]
    pub fn clear_transport(mut self) -> Self {
        self.transport = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetVirtualDesktopTransportBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("reason")?;
        let field_1 = fields.nullable("transport")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            transport: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetVirtualDesktopTransportBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "transport", &self.transport)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetVirtualDesktopTransportBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetVirtualDesktopTransportBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
