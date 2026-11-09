// this file is @generated
use super::backup_target_source_request::BackupTargetSourceRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateBackupTargetCrdRequestBody {
    /// Optional description (DB-only, not stored in CRD)
    pub description: Option<Option<String>>,

    /// Skip TLS certificate verification when probing the S3 endpoint.
    /// Intended for development (self-signed certs). Defaults to false.
    /// Ignored for `internal` source, which is reached through the bucket's
    /// own in-cluster storage gateway.
    pub insecure: Option<bool>,

    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    pub name: String,

    /// Days of backups and WAL archives to keep before expiring them, 1..=35.
    /// Omitted means the platform default (7 days).
    pub retention_days: Option<Option<i32>>,

    pub source: BackupTargetSourceRequest,

    /// User-defined tags (DB-only, not stored in CRD)
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateBackupTargetCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, source: impl Into<BackupTargetSourceRequest>) -> Self {
        Self {
            description: None,
            insecure: None,
            name: name.into(),
            retention_days: None,
            source: source.into(),
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `insecure`.
    #[must_use]
    pub fn insecure(mut self, insecure: impl Into<bool>) -> Self {
        self.insecure = Some(insecure.into());
        self
    }

    /// Sets `retention_days`.
    #[must_use]
    pub fn retention_days(mut self, retention_days: impl Into<i32>) -> Self {
        self.retention_days = Some(Some(retention_days.into()));
        self
    }

    /// Sends `retention_days` as `null`, clearing it.
    #[must_use]
    pub fn clear_retention_days(mut self) -> Self {
        self.retention_days = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateBackupTargetCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.optional("insecure")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.nullable("retention_days")?;
        let field_4 = fields.required("source")?;
        let field_5 = fields.optional("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            insecure: field_1,
            name: field_2,
            retention_days: field_3,
            source: field_4,
            tags: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateBackupTargetCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "insecure", &self.insecure)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "retention_days", &self.retention_days)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateBackupTargetCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateBackupTargetCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
