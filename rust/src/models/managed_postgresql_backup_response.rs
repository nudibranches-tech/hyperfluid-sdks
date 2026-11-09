// this file is @generated
use super::backup_origin::BackupOrigin;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlBackupResponse {
    pub backup_id: Option<String>,

    pub backup_name: Option<String>,

    pub cnpg_backup_name: Option<String>,

    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub error: Option<String>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub managed_postgresql_id: uuid::Uuid,

    pub method: String,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub origin: BackupOrigin,

    pub phase: String,

    pub scheduled_backup_name: Option<String>,

    pub size_bytes: Option<i64>,

    pub slug: String,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub stopped_at: Option<chrono::DateTime<chrono::Utc>>,

    pub target: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlBackupResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        managed_postgresql_id: uuid::Uuid,
        method: impl Into<String>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        origin: impl Into<BackupOrigin>,
        phase: impl Into<String>,
        slug: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            backup_id: None,
            backup_name: None,
            cnpg_backup_name: None,
            conditions: None,
            created_at,
            error: None,
            harbor_id,
            id,
            managed_postgresql_id,
            method: method.into(),
            name: name.into(),
            organization_id,
            origin: origin.into(),
            phase: phase.into(),
            scheduled_backup_name: None,
            size_bytes: None,
            slug: slug.into(),
            started_at: None,
            stopped_at: None,
            target: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlBackupResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup_id")?;
        let field_1 = fields.optional("backup_name")?;
        let field_2 = fields.optional("cnpg_backup_name")?;
        let field_3 = fields.optional("conditions")?;
        let field_4 = fields.required("created_at")?;
        let field_5 = fields.optional("error")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("managed_postgresql_id")?;
        let field_9 = fields.required("method")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.required("origin")?;
        let field_13 = fields.required("phase")?;
        let field_14 = fields.optional("scheduled_backup_name")?;
        let field_15 = fields.optional("size_bytes")?;
        let field_16 = fields.required("slug")?;
        let field_17 = fields.optional("started_at")?;
        let field_18 = fields.optional("stopped_at")?;
        let field_19 = fields.optional("target")?;
        let field_20 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_id: field_0,
            backup_name: field_1,
            cnpg_backup_name: field_2,
            conditions: field_3,
            created_at: field_4,
            error: field_5,
            harbor_id: field_6,
            id: field_7,
            managed_postgresql_id: field_8,
            method: field_9,
            name: field_10,
            organization_id: field_11,
            origin: field_12,
            phase: field_13,
            scheduled_backup_name: field_14,
            size_bytes: field_15,
            slug: field_16,
            started_at: field_17,
            stopped_at: field_18,
            target: field_19,
            updated_at: field_20,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlBackupResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_id", &self.backup_id)?;
        crate::models::codec::put_some(out, "backup_name", &self.backup_name)?;
        crate::models::codec::put_some(out, "cnpg_backup_name", &self.cnpg_backup_name)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("managed_postgresql_id", &self.managed_postgresql_id)?;
        out.put("method", &self.method)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("origin", &self.origin)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "scheduled_backup_name", &self.scheduled_backup_name)?;
        crate::models::codec::put_some(out, "size_bytes", &self.size_bytes)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "stopped_at", &self.stopped_at)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlBackupResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlBackupResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
