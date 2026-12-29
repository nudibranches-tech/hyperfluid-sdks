// this file is @generated
use super::flink_deployment_mode_dto::FlinkDeploymentModeDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkHfDeploymentResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: Option<uuid::Uuid>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub job_state: Option<String>,

    pub last_checkpoint_at: Option<chrono::DateTime<chrono::Utc>>,

    pub last_savepoint_path: Option<String>,

    pub lifecycle_state: Option<String>,

    pub message: Option<String>,

    pub mode: FlinkDeploymentModeDto,

    pub name: String,

    pub organization_id: uuid::Uuid,

    pub phase: String,

    pub ram_mib: i64,

    /// The request as it was sent: no default is added to it.
    pub spec: std::collections::HashMap<String, serde_json::Value>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// The footprint counted against the organization's compute quota, at the deployment's
    /// ceiling.
    pub vcpu_millis: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkHfDeploymentResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        mode: impl Into<FlinkDeploymentModeDto>,
        name: impl Into<String>,
        organization_id: uuid::Uuid,
        phase: impl Into<String>,
        ram_mib: i64,
        spec: std::collections::HashMap<String, serde_json::Value>,
        updated_at: chrono::DateTime<chrono::Utc>,
        vcpu_millis: i64,
    ) -> Self {
        Self {
            created_at,
            created_by: None,
            harbor_id,
            id,
            job_state: None,
            last_checkpoint_at: None,
            last_savepoint_path: None,
            lifecycle_state: None,
            message: None,
            mode: mode.into(),
            name: name.into(),
            organization_id,
            phase: phase.into(),
            ram_mib,
            spec,
            updated_at,
            vcpu_millis,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkHfDeploymentResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("created_by")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.optional("job_state")?;
        let field_5 = fields.optional("last_checkpoint_at")?;
        let field_6 = fields.optional("last_savepoint_path")?;
        let field_7 = fields.optional("lifecycle_state")?;
        let field_8 = fields.optional("message")?;
        let field_9 = fields.required("mode")?;
        let field_10 = fields.required("name")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.required("phase")?;
        let field_13 = fields.required("ram_mib")?;
        let field_14 = fields.required("spec")?;
        let field_15 = fields.required("updated_at")?;
        let field_16 = fields.required("vcpu_millis")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            harbor_id: field_2,
            id: field_3,
            job_state: field_4,
            last_checkpoint_at: field_5,
            last_savepoint_path: field_6,
            lifecycle_state: field_7,
            message: field_8,
            mode: field_9,
            name: field_10,
            organization_id: field_11,
            phase: field_12,
            ram_mib: field_13,
            spec: field_14,
            updated_at: field_15,
            vcpu_millis: field_16,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkHfDeploymentResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "job_state", &self.job_state)?;
        crate::models::codec::put_some(out, "last_checkpoint_at", &self.last_checkpoint_at)?;
        crate::models::codec::put_some(out, "last_savepoint_path", &self.last_savepoint_path)?;
        crate::models::codec::put_some(out, "lifecycle_state", &self.lifecycle_state)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("mode", &self.mode)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("phase", &self.phase)?;
        out.put("ram_mib", &self.ram_mib)?;
        out.put("spec", &self.spec)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("vcpu_millis", &self.vcpu_millis)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkHfDeploymentResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkHfDeploymentResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
