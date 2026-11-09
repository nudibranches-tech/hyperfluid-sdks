// this file is @generated
use super::{
    managed_postgresql_import_compression::ManagedPostgresqlImportCompression,
    managed_postgresql_import_condition::ManagedPostgresqlImportCondition,
    managed_postgresql_import_format::ManagedPostgresqlImportFormat,
    managed_postgresql_import_phase::ManagedPostgresqlImportPhase,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportCrdResponse {
    pub bucket_name: String,

    pub cluster_name: String,

    pub completed_at: Option<String>,

    pub compression: ManagedPostgresqlImportCompression,

    pub conditions: Vec<ManagedPostgresqlImportCondition>,

    pub error: Option<String>,

    pub error_code: Option<String>,

    pub file_name: String,

    pub format: ManagedPostgresqlImportFormat,

    pub job_name: Option<String>,

    pub object_key: String,

    pub phase: Option<ManagedPostgresqlImportPhase>,

    pub size_bytes: i64,

    pub started_at: Option<String>,

    pub user_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket_name: impl Into<String>,
        cluster_name: impl Into<String>,
        compression: impl Into<ManagedPostgresqlImportCompression>,
        conditions: Vec<ManagedPostgresqlImportCondition>,
        file_name: impl Into<String>,
        format: impl Into<ManagedPostgresqlImportFormat>,
        object_key: impl Into<String>,
        size_bytes: i64,
        user_name: impl Into<String>,
    ) -> Self {
        Self {
            bucket_name: bucket_name.into(),
            cluster_name: cluster_name.into(),
            completed_at: None,
            compression: compression.into(),
            conditions,
            error: None,
            error_code: None,
            file_name: file_name.into(),
            format: format.into(),
            job_name: None,
            object_key: object_key.into(),
            phase: None,
            size_bytes,
            started_at: None,
            user_name: user_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportCrdResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket_name")?;
        let field_1 = fields.required("cluster_name")?;
        let field_2 = fields.optional("completed_at")?;
        let field_3 = fields.required("compression")?;
        let field_4 = fields.required("conditions")?;
        let field_5 = fields.optional("error")?;
        let field_6 = fields.optional("error_code")?;
        let field_7 = fields.required("file_name")?;
        let field_8 = fields.required("format")?;
        let field_9 = fields.optional("job_name")?;
        let field_10 = fields.required("object_key")?;
        let field_11 = fields.optional("phase")?;
        let field_12 = fields.required("size_bytes")?;
        let field_13 = fields.optional("started_at")?;
        let field_14 = fields.required("user_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket_name: field_0,
            cluster_name: field_1,
            completed_at: field_2,
            compression: field_3,
            conditions: field_4,
            error: field_5,
            error_code: field_6,
            file_name: field_7,
            format: field_8,
            job_name: field_9,
            object_key: field_10,
            phase: field_11,
            size_bytes: field_12,
            started_at: field_13,
            user_name: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportCrdResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket_name", &self.bucket_name)?;
        out.put("cluster_name", &self.cluster_name)?;
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("compression", &self.compression)?;
        out.put("conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "error_code", &self.error_code)?;
        out.put("file_name", &self.file_name)?;
        out.put("format", &self.format)?;
        crate::models::codec::put_some(out, "job_name", &self.job_name)?;
        out.put("object_key", &self.object_key)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("user_name", &self.user_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportCrdResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportCrdResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
