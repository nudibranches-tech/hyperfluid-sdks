// this file is @generated
use super::virtual_desktop_transport_log::VirtualDesktopTransportLog;

/// The per-desktop transport override changed (ADR-0094). No longer
/// written since ADR-0097 removed the override; kept so the rows written
/// before stay readable. Set, changed
/// or removed by the owner, or by a break-glass holder with a reason.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventVirtualDesktopTransportVariant {
    pub data: VirtualDesktopTransportLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventVirtualDesktopTransportVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: VirtualDesktopTransportLog) -> Self {
        Self {
            data,
            r#type: "virtual_desktop_transport".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventVirtualDesktopTransportVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogEventVirtualDesktopTransportVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventVirtualDesktopTransportVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventVirtualDesktopTransportVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
