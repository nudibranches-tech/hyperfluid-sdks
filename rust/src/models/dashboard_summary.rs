// this file is @generated
use super::dashboard_status::DashboardStatus;

/// List-item projection — widgets omitted so the list page stays light.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DashboardSummary {
    pub container_app_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    /// Set on trash listings only.
    pub deleted_at: Option<chrono::DateTime<chrono::Utc>>,

    pub description: Option<String>,

    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub status: DashboardStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub widget_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        status: impl Into<DashboardStatus>,
        updated_at: chrono::DateTime<chrono::Utc>,
        widget_count: i64,
    ) -> Self {
        Self {
            container_app_id: None,
            created_at,
            created_by,
            deleted_at: None,
            description: None,
            harbor_id: None,
            id,
            name: name.into(),
            organization_id,
            status: status.into(),
            updated_at,
            widget_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DashboardSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container_app_id")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("created_by")?;
        let field_3 = fields.optional("deleted_at")?;
        let field_4 = fields.optional("description")?;
        let field_5 = fields.optional("harbor_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("name")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("status")?;
        let field_10 = fields.required("updated_at")?;
        let field_11 = fields.required("widget_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_app_id: field_0,
            created_at: field_1,
            created_by: field_2,
            deleted_at: field_3,
            description: field_4,
            harbor_id: field_5,
            id: field_6,
            name: field_7,
            organization_id: field_8,
            status: field_9,
            updated_at: field_10,
            widget_count: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DashboardSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "deleted_at", &self.deleted_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("widget_count", &self.widget_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DashboardSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DashboardSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
