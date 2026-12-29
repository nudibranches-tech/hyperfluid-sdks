// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineResponseData {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub name: String,

    pub org_id: uuid::Uuid,

    /// Cron expression, `one_off` or `manual`: a manual pipeline has no
    /// schedule to suspend.
    pub schedule: Option<String>,

    /// `true` while the pipeline is scheduling runs — the inverse of
    /// `suspended`, kept as the field older clients read.
    pub status: bool,

    /// Whether the underlying CronJob is suspended (no new scheduled runs).
    pub suspended: bool,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        org_id: uuid::Uuid,
        status: bool,
        suspended: bool,
        r#type: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            harbor_id,
            id,
            name: name.into(),
            org_id,
            schedule: None,
            status,
            suspended,
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineResponseData {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("org_id")?;
        let field_5 = fields.optional("schedule")?;
        let field_6 = fields.required("status")?;
        let field_7 = fields.required("suspended")?;
        let field_8 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            harbor_id: field_1,
            id: field_2,
            name: field_3,
            org_id: field_4,
            schedule: field_5,
            status: field_6,
            suspended: field_7,
            r#type: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineResponseData {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("org_id", &self.org_id)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("status", &self.status)?;
        out.put("suspended", &self.suspended)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineResponseData {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineResponseData {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
