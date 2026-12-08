// this file is @generated
use super::{
    install_media::InstallMedia, virtual_machine_applied_dto::VirtualMachineAppliedDto,
    virtual_machine_desktop_response::VirtualMachineDesktopResponse,
    virtual_machine_disk_dto::VirtualMachineDiskDto,
    virtual_machine_media_dto::VirtualMachineMediaDto,
    virtual_machine_network_response::VirtualMachineNetworkResponse,
    workload_placement_view::WorkloadPlacementView,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineResponse {
    pub applied: Option<VirtualMachineAppliedDto>,

    /// The volume the virtual machine asks to boot from instead of its root
    /// disk (`spec.bootDisk`, ADR-0079 D6), applied at the next restart. Set
    /// by the single-VM read only; absent means the root disk.
    pub boot_disk: Option<String>,

    /// The boot order the virtual machine asks for (`spec.bootOrder`),
    /// applied at the next restart. Set by the single-VM read only; absent
    /// means the built-in order.
    pub boot_order: Option<Vec<String>>,

    /// Observed guest capabilities: which consoles are attached, whether the
    /// guest agent is connected, and the guest OS when it reports one. `None`
    /// until the operator has seen a `VirtualMachineInstance`.
    pub capabilities: Option<serde_json::Value>,

    pub conditions: Option<serde_json::Value>,

    pub cpu: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub description: Option<String>,

    pub desktop: Option<VirtualMachineDesktopResponse>,

    pub disk: String,

    /// The volumes attached as extra disks, in the order the operator reports
    /// them. Always present: a VM with no data disk has an empty list.
    pub disks: Vec<VirtualMachineDiskDto>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub image_key: String,

    pub image_source_ref: String,

    /// Percentage of the root disk imported so far; present only while the
    /// import runs.
    pub import_progress: Option<i32>,

    pub install_media: Option<InstallMedia>,

    pub ip_address: Option<String>,

    /// The ISO images the virtual machine asks for as CD-ROMs (`spec.media`),
    /// applied at the next restart. Set by the single-VM read only.
    pub media: Option<Vec<VirtualMachineMediaDto>>,

    pub memory: String,

    pub name: String,

    pub network: VirtualMachineNetworkResponse,

    pub organization_id: uuid::Uuid,

    /// Whether the virtual machine has changes only a restart applies (its
    /// `RestartRequired` condition is True; the reason says which kind).
    /// Absent from an older console.
    pub pending_restart: Option<bool>,

    pub phase: Option<String>,

    pub placement: Option<WorkloadPlacementView>,

    /// Whether the owner turned port forwarding on for this VM
    /// (`spec.portForward`, ADR-0062), as the operator last reported it.
    /// Tunnels open only while the platform's rules allow them too. Absent
    /// (an older console) reads as off.
    pub port_forward: Option<bool>,

    /// Whether the platform allows port forwarding for this VM's organization:
    /// the effective `virtual_machines_port_forward` security rule, which folds
    /// in the platform-wide `port_forward` rule and the availability. Off means
    /// a platform administrator must allow it before the owner's flag
    /// (`port_forward`) can take effect. Read-only, never accepted as input.
    /// An older console does not send it.
    pub port_forward_allowed: Option<bool>,

    /// Whether the root disk was handed over to a volume
    /// (`spec.rootDisk.released`, ADR-0079 D7). Set by the single-VM read
    /// only; absent means the virtual machine still owns its root disk.
    pub root_disk_released: Option<bool>,

    pub running: bool,

    pub slug: String,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub user_data_secret_name: Option<String>,

    pub vmi_name: Option<String>,

    /// Whether the root disk is backed up (`spec.volumeBackup`). Set by the single-VM read only;
    /// `null` elsewhere or when the resource could not be read.
    pub volume_backup_enabled: Option<bool>,

    /// The backup target (its name) the root disk's points go to, `null` for the platform's.
    pub volume_backup_target: Option<String>,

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
        disks: Vec<VirtualMachineDiskDto>,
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
            applied: None,
            boot_disk: None,
            boot_order: None,
            capabilities: None,
            conditions: None,
            cpu: cpu.into(),
            created_at,
            description: None,
            desktop: None,
            disk: disk.into(),
            disks,
            harbor_id,
            id,
            image_key: image_key.into(),
            image_source_ref: image_source_ref.into(),
            import_progress: None,
            install_media: None,
            ip_address: None,
            media: None,
            memory: memory.into(),
            name: name.into(),
            network,
            organization_id,
            pending_restart: None,
            phase: None,
            placement: None,
            port_forward: None,
            port_forward_allowed: None,
            root_disk_released: None,
            running,
            slug: slug.into(),
            tags,
            updated_at,
            user_data_secret_name: None,
            vmi_name: None,
            volume_backup_enabled: None,
            volume_backup_target: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied")?;
        let field_1 = fields.optional("boot_disk")?;
        let field_2 = fields.optional("boot_order")?;
        let field_3 = fields.optional("capabilities")?;
        let field_4 = fields.optional("conditions")?;
        let field_5 = fields.required("cpu")?;
        let field_6 = fields.required("created_at")?;
        let field_7 = fields.optional("description")?;
        let field_8 = fields.optional("desktop")?;
        let field_9 = fields.required("disk")?;
        let field_10 = fields.required("disks")?;
        let field_11 = fields.required("harbor_id")?;
        let field_12 = fields.required("id")?;
        let field_13 = fields.required("image_key")?;
        let field_14 = fields.required("image_source_ref")?;
        let field_15 = fields.optional("import_progress")?;
        let field_16 = fields.optional("install_media")?;
        let field_17 = fields.optional("ip_address")?;
        let field_18 = fields.optional("media")?;
        let field_19 = fields.required("memory")?;
        let field_20 = fields.required("name")?;
        let field_21 = fields.required("network")?;
        let field_22 = fields.required("organization_id")?;
        let field_23 = fields.optional("pending_restart")?;
        let field_24 = fields.optional("phase")?;
        let field_25 = fields.optional("placement")?;
        let field_26 = fields.optional("port_forward")?;
        let field_27 = fields.optional("port_forward_allowed")?;
        let field_28 = fields.optional("root_disk_released")?;
        let field_29 = fields.required("running")?;
        let field_30 = fields.required("slug")?;
        let field_31 = fields.required("tags")?;
        let field_32 = fields.required("updated_at")?;
        let field_33 = fields.optional("user_data_secret_name")?;
        let field_34 = fields.optional("vmi_name")?;
        let field_35 = fields.optional("volume_backup_enabled")?;
        let field_36 = fields.optional("volume_backup_target")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            boot_disk: field_1,
            boot_order: field_2,
            capabilities: field_3,
            conditions: field_4,
            cpu: field_5,
            created_at: field_6,
            description: field_7,
            desktop: field_8,
            disk: field_9,
            disks: field_10,
            harbor_id: field_11,
            id: field_12,
            image_key: field_13,
            image_source_ref: field_14,
            import_progress: field_15,
            install_media: field_16,
            ip_address: field_17,
            media: field_18,
            memory: field_19,
            name: field_20,
            network: field_21,
            organization_id: field_22,
            pending_restart: field_23,
            phase: field_24,
            placement: field_25,
            port_forward: field_26,
            port_forward_allowed: field_27,
            root_disk_released: field_28,
            running: field_29,
            slug: field_30,
            tags: field_31,
            updated_at: field_32,
            user_data_secret_name: field_33,
            vmi_name: field_34,
            volume_backup_enabled: field_35,
            volume_backup_target: field_36,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        crate::models::codec::put_some(out, "boot_disk", &self.boot_disk)?;
        crate::models::codec::put_some(out, "boot_order", &self.boot_order)?;
        crate::models::codec::put_some(out, "capabilities", &self.capabilities)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("cpu", &self.cpu)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "desktop", &self.desktop)?;
        out.put("disk", &self.disk)?;
        out.put("disks", &self.disks)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("image_key", &self.image_key)?;
        out.put("image_source_ref", &self.image_source_ref)?;
        crate::models::codec::put_some(out, "import_progress", &self.import_progress)?;
        crate::models::codec::put_some(out, "install_media", &self.install_media)?;
        crate::models::codec::put_some(out, "ip_address", &self.ip_address)?;
        crate::models::codec::put_some(out, "media", &self.media)?;
        out.put("memory", &self.memory)?;
        out.put("name", &self.name)?;
        out.put("network", &self.network)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "pending_restart", &self.pending_restart)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "port_forward_allowed", &self.port_forward_allowed)?;
        crate::models::codec::put_some(out, "root_disk_released", &self.root_disk_released)?;
        out.put("running", &self.running)?;
        out.put("slug", &self.slug)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "user_data_secret_name", &self.user_data_secret_name)?;
        crate::models::codec::put_some(out, "vmi_name", &self.vmi_name)?;
        crate::models::codec::put_some(out, "volume_backup_enabled", &self.volume_backup_enabled)?;
        crate::models::codec::put_some(out, "volume_backup_target", &self.volume_backup_target)?;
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
