// this file is @generated

/// Audit payload for an import started into a managed PostgreSQL instance.
/// The actor is the enclosing request's `oauth_id`.
///
/// Identifies what was loaded and as whom; never the object's contents or a
/// presigned URL.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportCreatedLog {
    pub bucket_name: String,

    /// `none` or `gzip`.
    pub compression: String,

    /// PostgreSQL role the import runs as.
    pub db_username: String,

    /// `plain`, `custom` or `tar`.
    pub format: String,

    pub import_id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub object_key: String,

    /// `<harbor_slug>/<managed_postgresql_id>/<import_id>`, the import's HRN
    /// path, named `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub size_bytes: i64,

    /// Database the import writes into.
    pub target_database: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportCreatedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        compression: impl Into<String>,
        db_username: impl Into<String>,
        format: impl Into<String>,
        import_id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        object_key: impl Into<String>,
        resource_id: impl Into<String>,
        size_bytes: i64,
        target_database: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression: compression.into(),
            db_username: db_username.into(),
            format: format.into(),
            import_id,
            managed_postgresql_id,
            object_key: object_key.into(),
            resource_id: resource_id.into(),
            size_bytes,
            target_database: target_database.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportCreatedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("compression")?;
        let field_2 = fields.required("db_username")?;
        let field_3 = fields.required("format")?;
        let field_4 = fields.required("import_id")?;
        let field_5 = fields.required("managed_postgresql_id")?;
        let field_6 = fields.required("object_key")?;
        let field_7 = fields.required("resource_id")?;
        let field_8 = fields.required("size_bytes")?;
        let field_9 = fields.required("target_database")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            compression: field_1,
            db_username: field_2,
            format: field_3,
            import_id: field_4,
            managed_postgresql_id: field_5,
            object_key: field_6,
            resource_id: field_7,
            size_bytes: field_8,
            target_database: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportCreatedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("compression", &self.compression)?;
        out.put("db_username", &self.db_username)?;
        out.put("format", &self.format)?;
        out.put("import_id", &self.import_id)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        out.put("object_key", &self.object_key)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("size_bytes", &self.size_bytes)?;
        out.put("target_database", &self.target_database)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportCreatedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportCreatedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
