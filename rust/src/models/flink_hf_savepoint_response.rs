// this file is @generated
use super::flink_savepoint_trigger_dto::FlinkSavepointTriggerDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkHfSavepointResponse {
    pub completed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: Option<uuid::Uuid>,

    /// Absent once the deployment is deleted: the savepoint stays and can be restored from.
    pub deployment_id: Option<uuid::Uuid>,

    pub deployment_name: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub message: Option<String>,

    pub name: Option<String>,

    pub organization_id: uuid::Uuid,

    pub path: Option<String>,

    pub phase: String,

    pub trigger: FlinkSavepointTriggerDto,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkHfSavepointResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        deployment_name: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        phase: impl Into<String>,
        trigger: impl Into<FlinkSavepointTriggerDto>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            completed_at: None,
            created_at,
            created_by: None,
            deployment_id: None,
            deployment_name: deployment_name.into(),
            harbor_id,
            id,
            message: None,
            name: None,
            organization_id,
            path: None,
            phase: phase.into(),
            trigger: trigger.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkHfSavepointResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("completed_at")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("created_by")?;
        let field_3 = fields.optional("deployment_id")?;
        let field_4 = fields.required("deployment_name")?;
        let field_5 = fields.required("harbor_id")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("message")?;
        let field_8 = fields.optional("name")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.optional("path")?;
        let field_11 = fields.required("phase")?;
        let field_12 = fields.required("trigger")?;
        let field_13 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            completed_at: field_0,
            created_at: field_1,
            created_by: field_2,
            deployment_id: field_3,
            deployment_name: field_4,
            harbor_id: field_5,
            id: field_6,
            message: field_7,
            name: field_8,
            organization_id: field_9,
            path: field_10,
            phase: field_11,
            trigger: field_12,
            updated_at: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkHfSavepointResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "completed_at", &self.completed_at)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "deployment_id", &self.deployment_id)?;
        out.put("deployment_name", &self.deployment_name)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        out.put("phase", &self.phase)?;
        out.put("trigger", &self.trigger)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkHfSavepointResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkHfSavepointResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
