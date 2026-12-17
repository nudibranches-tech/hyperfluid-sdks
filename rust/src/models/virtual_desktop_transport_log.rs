// this file is @generated
use super::desktop_transport::DesktopTransport;

/// Audit payload for a change of a desktop's transport override (ADR-0094).
/// Read only since ADR-0097: nothing writes it any more.
/// `None` on either side is "follow the default".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualDesktopTransportLog {
    pub from: Option<DesktopTransport>,

    /// The reason a break-glass holder gave. Absent for the owner.
    pub reason: Option<String>,

    pub to: Option<DesktopTransport>,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualDesktopTransportLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(virtual_machine_id: uuid::Uuid) -> Self {
        Self {
            from: None,
            reason: None,
            to: None,
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualDesktopTransportLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("from")?;
        let field_1 = fields.optional("reason")?;
        let field_2 = fields.optional("to")?;
        let field_3 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            reason: field_1,
            to: field_2,
            virtual_machine_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualDesktopTransportLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "from", &self.from)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualDesktopTransportLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualDesktopTransportLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
