// this file is @generated
use super::managed_postgresql_import_created_log::ManagedPostgresqlImportCreatedLog;

/// A principal started loading a staged dump into a managed PostgreSQL
/// instance. Recorded because the import replays arbitrary SQL as the
/// chosen database role, which is a write no other trail attributes to a
/// person.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventManagedPostgresqlImportCreatedVariant {
    pub data: ManagedPostgresqlImportCreatedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventManagedPostgresqlImportCreatedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: ManagedPostgresqlImportCreatedLog) -> Self {
        Self {
            data,
            r#type: "managed_postgresql_import_created".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventManagedPostgresqlImportCreatedVariant {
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

impl crate::models::codec::Encode for AuditLogEventManagedPostgresqlImportCreatedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventManagedPostgresqlImportCreatedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventManagedPostgresqlImportCreatedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
