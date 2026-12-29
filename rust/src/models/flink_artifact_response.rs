// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkArtifactResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub sha256: String,

    pub size_bytes: i64,

    pub uploaded_by: Option<uuid::Uuid>,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkArtifactResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        sha256: impl Into<String>,
        size_bytes: i64,
        version: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            harbor_id,
            id,
            name: name.into(),
            organization_id,
            sha256: sha256.into(),
            size_bytes,
            uploaded_by: None,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkArtifactResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("sha256")?;
        let field_6 = fields.required("size_bytes")?;
        let field_7 = fields.optional("uploaded_by")?;
        let field_8 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            harbor_id: field_1,
            id: field_2,
            name: field_3,
            organization_id: field_4,
            sha256: field_5,
            size_bytes: field_6,
            uploaded_by: field_7,
            version: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkArtifactResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("sha256", &self.sha256)?;
        out.put("size_bytes", &self.size_bytes)?;
        crate::models::codec::put_some(out, "uploaded_by", &self.uploaded_by)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkArtifactResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkArtifactResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
