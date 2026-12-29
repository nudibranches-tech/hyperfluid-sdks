// this file is @generated
use super::virtual_desktop_channel_rules_log::VirtualDesktopChannelRulesLog;

/// An organization administrator replaced the organization's rule on the
/// session channels of its virtual desktops: which
/// rights and limits, before and after.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventVirtualDesktopChannelRulesVariant {
    pub data: VirtualDesktopChannelRulesLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventVirtualDesktopChannelRulesVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: VirtualDesktopChannelRulesLog) -> Self {
        Self {
            data,
            r#type: "virtual_desktop_channel_rules".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventVirtualDesktopChannelRulesVariant {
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

impl crate::models::codec::Encode for AuditLogEventVirtualDesktopChannelRulesVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventVirtualDesktopChannelRulesVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventVirtualDesktopChannelRulesVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
