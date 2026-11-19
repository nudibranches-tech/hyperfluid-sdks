// this file is @generated
use super::{
    install_media::InstallMedia, virtual_machine_network_response::VirtualMachineNetworkResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineResponse {
    /// Observed guest capabilities: which consoles are attached, whether the
    /// guest agent is connected, and the guest OS when it reports one. `None`
    /// until the operator has seen a `VirtualMachineInstance`.
    pub capabilities: Option<serde_json::Value>,

    pub conditions: Option<serde_json::Value>,

    pub cpu: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub disk: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub image_key: String,

    pub image_source_ref: String,

    /// Percentage of the root disk imported so far; present only while the
    /// import runs.
    pub import_progress: Option<i32>,

    pub install_media: Option<InstallMedia>,

    pub ip_address: Option<String>,

    pub memory: String,

    pub name: String,

    pub network: VirtualMachineNetworkResponse,

    pub organization_id: uuid::Uuid,

    pub phase: Option<String>,

    pub running: bool,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub user_data_secret_name: Option<String>,

    pub vmi_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        disk: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        image_key: impl Into<String>,
        image_source_ref: impl Into<String>,
        memory: impl Into<String>,
        name: impl Into<String>,
        network: VirtualMachineNetworkResponse,
        organization_id: uuid::Uuid,
        running: bool,
        slug: impl Into<String>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            capabilities: None,
            conditions: None,
            cpu: cpu.into(),
            created_at,
            description: None,
            disk: disk.into(),
            harbor_id,
            id,
            image_key: image_key.into(),
            image_source_ref: image_source_ref.into(),
            import_progress: None,
            install_media: None,
            ip_address: None,
            memory: memory.into(),
            name: name.into(),
            network,
            organization_id,
            phase: None,
            running,
            slug: slug.into(),
            tags,
            updated_at,
            user_data_secret_name: None,
            vmi_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("capabilities")?;
        let field_1 = fields.optional("conditions")?;
        let field_2 = fields.required("cpu")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.optional("description")?;
        let field_5 = fields.required("disk")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.required("image_key")?;
        let field_9 = fields.required("image_source_ref")?;
        let field_10 = fields.optional("import_progress")?;
        let field_11 = fields.optional("install_media")?;
        let field_12 = fields.optional("ip_address")?;
        let field_13 = fields.required("memory")?;
        let field_14 = fields.required("name")?;
        let field_15 = fields.required("network")?;
        let field_16 = fields.required("organization_id")?;
        let field_17 = fields.optional("phase")?;
        let field_18 = fields.required("running")?;
        let field_19 = fields.required("slug")?;
        let field_20 = fields.required("tags")?;
        let field_21 = fields.required("updated_at")?;
        let field_22 = fields.optional("user_data_secret_name")?;
        let field_23 = fields.optional("vmi_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            capabilities: field_0,
            conditions: field_1,
            cpu: field_2,
            created_at: field_3,
            description: field_4,
            disk: field_5,
            harbor_id: field_6,
            id: field_7,
            image_key: field_8,
            image_source_ref: field_9,
            import_progress: field_10,
            install_media: field_11,
            ip_address: field_12,
            memory: field_13,
            name: field_14,
            network: field_15,
            organization_id: field_16,
            phase: field_17,
            running: field_18,
            slug: field_19,
            tags: field_20,
            updated_at: field_21,
            user_data_secret_name: field_22,
            vmi_name: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "capabilities", &self.capabilities)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("cpu", &self.cpu)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("disk", &self.disk)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("image_key", &self.image_key)?;
        out.put("image_source_ref", &self.image_source_ref)?;
        crate::models::codec::put_some(out, "import_progress", &self.import_progress)?;
        crate::models::codec::put_some(out, "install_media", &self.install_media)?;
        crate::models::codec::put_some(out, "ip_address", &self.ip_address)?;
        out.put("memory", &self.memory)?;
        out.put("name", &self.name)?;
        out.put("network", &self.network)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        out.put("running", &self.running)?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "user_data_secret_name", &self.user_data_secret_name)?;
        crate::models::codec::put_some(out, "vmi_name", &self.vmi_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
