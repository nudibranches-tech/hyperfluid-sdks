// this file is @generated
use super::schedule_state::ScheduleState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SavedQuery {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub data_dock_id: uuid::Uuid,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub schedule: Option<ScheduleState>,

    pub sql_text: String,

    pub tags: Vec<String>,

    pub title: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub visibility: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SavedQuery {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        data_dock_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        sql_text: impl Into<String>,
        tags: Vec<String>,
        title: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
        visibility: impl Into<String>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            data_dock_id,
            description: None,
            id,
            organization_id,
            schedule: None,
            sql_text: sql_text.into(),
            tags,
            title: title.into(),
            updated_at,
            visibility: visibility.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SavedQuery {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.required("data_dock_id")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.optional("schedule")?;
        let field_7 = fields.required("sql_text")?;
        let field_8 = fields.required("tags")?;
        let field_9 = fields.required("title")?;
        let field_10 = fields.required("updated_at")?;
        let field_11 = fields.required("visibility")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            data_dock_id: field_2,
            description: field_3,
            id: field_4,
            organization_id: field_5,
            schedule: field_6,
            sql_text: field_7,
            tags: field_8,
            title: field_9,
            updated_at: field_10,
            visibility: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SavedQuery {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("sql_text", &self.sql_text)?;
        out.put("tags", &self.tags)?;
        out.put("title", &self.title)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("visibility", &self.visibility)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SavedQuery {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SavedQuery {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
