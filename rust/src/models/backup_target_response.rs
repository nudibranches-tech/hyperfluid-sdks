// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BackupTargetResponse {
    pub access_key_secret_name: Option<String>,

    pub conditions: Option<serde_json::Value>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub destination_path: String,

    pub endpoint_url: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub insecure: bool,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: String,

    /// Set only on the platform's external target: the retention its operating
    /// party must configure there (Object Lock). Required, not verified.
    pub required_retention_days: Option<i32>,

    /// Days of backups and WAL archives this target keeps before expiring them.
    pub retention_days: i32,

    pub secret_access_key_secret_name: Option<String>,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        destination_path: impl Into<String>,
        endpoint_url: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        insecure: bool,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<String>,
        retention_days: i32,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            access_key_secret_name: None,
            conditions: None,
            created_at,
            description: None,
            destination_path: destination_path.into(),
            endpoint_url: endpoint_url.into(),
            harbor_id,
            id,
            insecure,
            name: name.into(),
            organization_id,
            phase: phase.into(),
            required_retention_days: None,
            retention_days,
            secret_access_key_secret_name: None,
            slug: slug.into(),
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BackupTargetResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("access_key_secret_name")?;
        let field_1 = fields.optional("conditions")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("destination_path")?;
        let field_5 = fields.required("endpoint_url")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("insecure")?;
        let field_9 = fields.required("name")?;
        let field_10 = fields.required("organization_id")?;
        let field_11 = fields.required("phase")?;
        let field_12 = fields.optional("required_retention_days")?;
        let field_13 = fields.required("retention_days")?;
        let field_14 = fields.optional("secret_access_key_secret_name")?;
        let field_15 = fields.required("slug")?;
        let field_16 = fields.required("tags")?;
        let field_17 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_secret_name: field_0,
            conditions: field_1,
            created_at: field_2,
            description: field_3,
            destination_path: field_4,
            endpoint_url: field_5,
            harbor_id: field_6,
            id: field_7,
            insecure: field_8,
            name: field_9,
            organization_id: field_10,
            phase: field_11,
            required_retention_days: field_12,
            retention_days: field_13,
            secret_access_key_secret_name: field_14,
            slug: field_15,
            tags: field_16,
            updated_at: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BackupTargetResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "access_key_secret_name",
            &self.access_key_secret_name,
        )?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("destination_path", &self.destination_path)?;
        out.put("endpoint_url", &self.endpoint_url)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("insecure", &self.insecure)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(
            out,
            "required_retention_days",
            &self.required_retention_days,
        )?;
        out.put("retention_days", &self.retention_days)?;
        crate::models::codec::put_some(
            out,
            "secret_access_key_secret_name",
            &self.secret_access_key_secret_name,
        )?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BackupTargetResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BackupTargetResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
