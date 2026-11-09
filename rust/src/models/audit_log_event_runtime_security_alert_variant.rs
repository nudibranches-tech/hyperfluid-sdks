// this file is @generated
use super::runtime_security_alert_log::RuntimeSecurityAlertLog;

/// A runtime-security detection fired on a node. Emitted by Falco and
/// ingested through the internal runtime-security router.
///
/// Attribution is best-effort: the enclosing request's `organization_id`
/// is `None` for platform namespaces and for anything the namespace-label
/// resolver could not place. Those are surfaced as "unattributed", never
/// silently dropped — see `runtime_security::attribution`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventRuntimeSecurityAlertVariant {
    pub data: RuntimeSecurityAlertLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventRuntimeSecurityAlertVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: RuntimeSecurityAlertLog) -> Self {
        Self {
            data,
            r#type: "runtime_security_alert".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventRuntimeSecurityAlertVariant {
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

impl crate::models::codec::Encode for AuditLogEventRuntimeSecurityAlertVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventRuntimeSecurityAlertVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventRuntimeSecurityAlertVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
