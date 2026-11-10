// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlBackupCrdResponse {
    pub backup_id: Option<String>,

    pub backup_name: Option<String>,

    pub cluster_name: String,

    pub cnpg_backup_name: Option<String>,

    pub error: Option<String>,

    pub method: String,

    pub phase: Option<String>,

    pub started_at: Option<String>,

    pub stopped_at: Option<String>,

    pub target: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlBackupCrdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(cluster_name: impl Into<String>, method: impl Into<String>) -> Self {
        Self {
            backup_id: None,
            backup_name: None,
            cluster_name: cluster_name.into(),
            cnpg_backup_name: None,
            error: None,
            method: method.into(),
            phase: None,
            started_at: None,
            stopped_at: None,
            target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlBackupCrdResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup_id")?;
        let field_1 = fields.optional("backup_name")?;
        let field_2 = fields.required("cluster_name")?;
        let field_3 = fields.optional("cnpg_backup_name")?;
        let field_4 = fields.optional("error")?;
        let field_5 = fields.required("method")?;
        let field_6 = fields.optional("phase")?;
        let field_7 = fields.optional("started_at")?;
        let field_8 = fields.optional("stopped_at")?;
        let field_9 = fields.optional("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_id: field_0,
            backup_name: field_1,
            cluster_name: field_2,
            cnpg_backup_name: field_3,
            error: field_4,
            method: field_5,
            phase: field_6,
            started_at: field_7,
            stopped_at: field_8,
            target: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlBackupCrdResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_id", &self.backup_id)?;
        crate::models::codec::put_some(out, "backup_name", &self.backup_name)?;
        out.put("cluster_name", &self.cluster_name)?;
        crate::models::codec::put_some(out, "cnpg_backup_name", &self.cnpg_backup_name)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("method", &self.method)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        crate::models::codec::put_some(out, "stopped_at", &self.stopped_at)?;
        crate::models::codec::put_some(out, "target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlBackupCrdResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlBackupCrdResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
