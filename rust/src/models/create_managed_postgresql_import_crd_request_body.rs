// this file is @generated
use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateManagedPostgresqlImportCrdRequestBody {
    /// Bucket the file was staged in (one of the instance's harbor's).
    pub bucket_name: String,

    pub compression: Option<Option<ManagedPostgresqlImportCompression>>,

    pub format: ManagedPostgresqlImportFormat,

    /// The database user the import runs as. Must be a Ready `editor` of this
    /// instance: every object the import creates is owned by that role.
    pub managed_postgresql_user_id: uuid::Uuid,

    /// The `object_key` prepare-upload returned.
    pub object_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlImportCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        format: impl Into<ManagedPostgresqlImportFormat>,
        managed_postgresql_user_id: uuid::Uuid,
        object_key: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            compression: None,
            format: format.into(),
            managed_postgresql_user_id,
            object_key: object_key.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `compression`.
    #[must_use]
    pub fn compression(
        mut self,
        compression: impl Into<ManagedPostgresqlImportCompression>,
    ) -> Self {
        self.compression = Some(Some(compression.into()));
        self
    }

    /// Sends `compression` as `null`, clearing it.
    #[must_use]
    pub fn clear_compression(mut self) -> Self {
        self.compression = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateManagedPostgresqlImportCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.nullable("compression")?;
        let field_2 = fields.required("format")?;
        let field_3 = fields.required("managed_postgresql_user_id")?;
        let field_4 = fields.required("object_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            compression: field_1,
            format: field_2,
            managed_postgresql_user_id: field_3,
            object_key: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateManagedPostgresqlImportCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        crate::models::codec::put_some(out, "compression", &self.compression)?;
        out.put("format", &self.format)?;
        out.put(
            "managed_postgresql_user_id",
            &self.managed_postgresql_user_id,
        )?;
        out.put("object_key", &self.object_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateManagedPostgresqlImportCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateManagedPostgresqlImportCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
