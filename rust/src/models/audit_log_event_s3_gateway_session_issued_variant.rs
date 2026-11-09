// this file is @generated
use super::s3_gateway_session_issued_log::S3GatewaySessionIssuedLog;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventS3GatewaySessionIssuedVariant {
    pub data: S3GatewaySessionIssuedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventS3GatewaySessionIssuedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: S3GatewaySessionIssuedLog) -> Self {
        Self {
            data,
            r#type: "s3_gateway_session_issued".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventS3GatewaySessionIssuedVariant {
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

impl crate::models::codec::Encode for AuditLogEventS3GatewaySessionIssuedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventS3GatewaySessionIssuedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventS3GatewaySessionIssuedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
