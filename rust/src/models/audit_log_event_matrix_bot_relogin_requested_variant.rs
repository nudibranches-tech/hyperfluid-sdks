// this file is @generated
use super::matrix_bot_relogin_requested_log::MatrixBotReloginRequestedLog;

/// A user asked for an alert Matrix bot to log in again (ADR-0069 §7): the
/// operator then mounts the bot's password and recovery key in its notifier
/// for a bounded time. Best-effort after the write, like the agent's. Names
/// the bot and the secrets, never a value.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventMatrixBotReloginRequestedVariant {
    pub data: MatrixBotReloginRequestedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventMatrixBotReloginRequestedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: MatrixBotReloginRequestedLog) -> Self {
        Self {
            data,
            r#type: "matrix_bot_relogin_requested".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventMatrixBotReloginRequestedVariant {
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

impl crate::models::codec::Encode for AuditLogEventMatrixBotReloginRequestedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventMatrixBotReloginRequestedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventMatrixBotReloginRequestedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
