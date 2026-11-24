// this file is @generated
use super::service_account_credentials_issued_log::ServiceAccountCredentialsIssuedLog;

/// A service account's credentials left the console: downloaded, or a new
/// secret was requested (ADR-0062 S1b). Joins a tunnel opened as that
/// account to the principals who took its secret.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventServiceAccountCredentialsIssuedVariant {
    pub data: ServiceAccountCredentialsIssuedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventServiceAccountCredentialsIssuedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ServiceAccountCredentialsIssuedLog) -> Self {
        Self {
            data,
            r#type: "service_account_credentials_issued".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventServiceAccountCredentialsIssuedVariant {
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

impl crate::models::codec::Encode for AuditLogEventServiceAccountCredentialsIssuedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventServiceAccountCredentialsIssuedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventServiceAccountCredentialsIssuedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
