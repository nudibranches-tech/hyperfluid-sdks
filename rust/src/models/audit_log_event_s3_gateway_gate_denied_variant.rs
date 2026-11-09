// this file is @generated
use super::s3_gateway_gate_denied_log::S3GatewayGateDeniedLog;

/// A request the S3 gateway refused before any policy ran (unsigned,
/// unknown credential…). Unattributable to a principal by nature; kept
/// because it is the only record of a credential-forgery attempt.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventS3GatewayGateDeniedVariant {
    pub data: S3GatewayGateDeniedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventS3GatewayGateDeniedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: S3GatewayGateDeniedLog) -> Self {
        Self {
            data,
            r#type: "s3_gateway_gate_denied".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventS3GatewayGateDeniedVariant {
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

impl crate::models::codec::Encode for AuditLogEventS3GatewayGateDeniedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventS3GatewayGateDeniedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventS3GatewayGateDeniedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
