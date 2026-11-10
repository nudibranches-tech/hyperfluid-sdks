// this file is @generated
use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
    managed_postgresql_import_phase::ManagedPostgresqlImportPhase,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportResponse {
    pub bucket_name: String,

    pub compression: ManagedPostgresqlImportCompression,

    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub db_username: String,

    pub error: Option<String>,

    /// Stable machine-readable failure code, for clients to translate.
    pub error_code: Option<String>,

    pub etag: Option<String>,

    pub file_name: String,

    pub format: ManagedPostgresqlImportFormat,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    /// The `ManagedPostgreSQLUser` the import runs as; null once that user
    /// has been deleted (`db_username` still names the role).
    pub managed_postgresql_user_id: Option<uuid::Uuid>,

    pub name: String,

    pub object_key: String,

    pub organization_id: uuid::Uuid,

    pub phase: ManagedPostgresqlImportPhase,

    pub size_bytes: i64,

    pub slug: String,

    /// When the staged object was removed from the bucket.
    pub source_deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub stopped_at: Option<chrono::DateTime<chrono::Utc>>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        compression: impl Into<ManagedPostgresqlImportCompression>,
        created_at: chrono::DateTime<chrono::Utc>,
        db_username: impl Into<String>,
        file_name: impl Into<String>,
        format: impl Into<ManagedPostgresqlImportFormat>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        name: impl Into<String>,
        object_key: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<ManagedPostgresqlImportPhase>,
        size_bytes: i64,
        slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression: compression.into(),
            conditions: None,
            created_at,
            db_username: db_username.into(),
            error: None,
            error_code: None,
            etag: None,
            file_name: file_name.into(),
            format: format.into(),
            harbor_id,
            id,
            managed_postgresql_id,
            managed_postgresql_user_id: None,
            name: name.into(),
            object_key: object_key.into(),
            organization_id,
            phase: phase.into(),
            size_bytes,
            slug: slug.into(),
            source_deleted_at: None,
            started_at: None,
            stopped_at: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("compression")?;
        let field_2 = fields.optional("conditions")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("db_username")?;
        let field_5 = fields.optional("error")?;
        let field_6 = fields.optional("error_code")?;
        let field_7 = fields.optional("etag")?;
        let field_8 = fields.required("file_name")?;
        let field_9 = fields.required("format")?;
        let field_10 = fields.required("harbor_id")?;
        let field_11 = fields.required("id")?;
        let field_12 = fields.required("managed_postgresql_id")?;
        let field_13 = fields.optional("managed_postgresql_user_id")?;
        let field_14 = fields.required("name")?;
        let field_15 = fields.required("object_key")?;
        let field_16 = fields.required("organization_id")?;
        let field_17 = fields.required("phase")?;
        let field_18 = fields.required("size_bytes")?;
        let field_19 = fields.required("slug")?;
        let field_20 = fields.optional("source_deleted_at")?;
        let field_21 = fields.optional("started_at")?;
        let field_22 = fields.optional("stopped_at")?;
        let field_23 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            compression: field_1,
            conditions: field_2,
            created_at: field_3,
            db_username: field_4,
            error: field_5,
            error_code: field_6,
            etag: field_7,
            file_name: field_8,
            format: field_9,
            harbor_id: field_10,
            id: field_11,
            managed_postgresql_id: field_12,
            managed_postgresql_user_id: field_13,
            name: field_14,
            object_key: field_15,
            organization_id: field_16,
            phase: field_17,
            size_bytes: field_18,
            slug: field_19,
            source_deleted_at: field_20,
            started_at: field_21,
            stopped_at: field_22,
            updated_at: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("compression", &self.compression)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        out.put("db_username", &self.db_username)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        crate::models::codec::put_some(out, "etag", &self.etag)?;
        out.put("file_name", &self.file_name)?;
        out.put("format", &self.format)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        crate::models::codec::put_some(
            out,
            "managed_postgresql_user_id",
            &self.managed_postgresql_user_id,
        )?;
        out.put("name", &self.name)?;
        out.put("object_key", &self.object_key)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("phase", &self.phase)?;
        out.put("size_bytes", &self.size_bytes)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "source_deleted_at", &self.source_deleted_at)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "stopped_at", &self.stopped_at)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
