// this file is @generated
use super::{
    dashboard_status::DashboardStatus, dashboard_variable::DashboardVariable,
    dashboard_widget::DashboardWidget,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Dashboard {
    /// The Container App this dashboard belongs to, when it charts its custom
    /// metrics (issue #4727).
    pub container_app_id: Option<uuid::Uuid>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub description: Option<String>,

    pub harbor_id: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Auto-refresh cadence in seconds; `None` = manual only (issue #2958).
    pub refresh_interval_seconds: Option<i32>,

    pub spec_version: i32,

    pub status: DashboardStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Dashboard-level filters (issue #2948).
    pub variables: Option<Vec<DashboardVariable>>,

    pub widgets: Vec<DashboardWidget>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Dashboard {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        spec_version: i32,
        status: impl Into<DashboardStatus>,
        updated_at: chrono::DateTime<chrono::Utc>,
        widgets: Vec<DashboardWidget>,
    ) -> Self {
        Self {
            container_app_id: None,
            created_at,
            created_by,
            description: None,
            harbor_id: None,
            id,
            name: name.into(),
            organization_id,
            refresh_interval_seconds: None,
            spec_version,
            status: status.into(),
            updated_at,
            variables: None,
            widgets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Dashboard {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container_app_id")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("created_by")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.optional("harbor_id")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("organization_id")?;
        let field_8 = fields.optional("refresh_interval_seconds")?;
        let field_9 = fields.required("spec_version")?;
        let field_10 = fields.required("status")?;
        let field_11 = fields.required("updated_at")?;
        let field_12 = fields.optional("variables")?;
        let field_13 = fields.required("widgets")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_app_id: field_0,
            created_at: field_1,
            created_by: field_2,
            description: field_3,
            harbor_id: field_4,
            id: field_5,
            name: field_6,
            organization_id: field_7,
            refresh_interval_seconds: field_8,
            spec_version: field_9,
            status: field_10,
            updated_at: field_11,
            variables: field_12,
            widgets: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Dashboard {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(
            out,
            "refresh_interval_seconds",
            &self.refresh_interval_seconds,
        )?;
        out.put("spec_version", &self.spec_version)?;
        out.put("status", &self.status)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "variables", &self.variables)?;
        out.put("widgets", &self.widgets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Dashboard {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Dashboard {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
