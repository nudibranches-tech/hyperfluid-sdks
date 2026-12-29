// this file is @generated
use super::{
    placement_edit_dto::PlacementEditDto,
    virtual_machine_boot_disk_patch::VirtualMachineBootDiskPatch,
    virtual_machine_media_dto::VirtualMachineMediaDto,
    virtual_machine_port_dto::VirtualMachinePortDto,
    virtual_machine_resources_patch::VirtualMachineResourcesPatch,
    volume_backup_input::VolumeBackupInput, workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchVirtualMachineCrdRequestBody {
    pub boot_disk: Option<Option<VirtualMachineBootDiskPatch>>,

    /// The boot order, replacing the spec's: `rootDisk`,
    /// `bootDisk`, `installer` or `media:<name>`, at most 5, distinct. It
    /// sets the boot precedence: boot-layout devices it leaves out still boot
    /// after it, in the built-in order. Staged. `[]` returns to the built-in
    /// order; absent leaves it untouched.
    pub boot_order: Option<Option<Vec<String>>>,

    /// Optional description.
    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    /// The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the next restart or start, each
    /// imported as soon as it is staged. `[]` removes them all; absent leaves
    /// them untouched. Images come from the media catalogue
    /// (`GET …/virtual-machines/{instance_id}/media-catalog`).
    pub media: Option<Option<Vec<VirtualMachineMediaDto>>>,

    /// The ports the guest serves, replacing the declared ones. Only declared
    /// ports are reachable from the rest of the environment. Absent leaves the
    /// declaration untouched; an empty list closes every port. Takes effect
    /// within seconds, without a restart.
    pub network_ports: Option<Option<Vec<VirtualMachinePortDto>>>,

    pub placement: Option<Option<PlacementEditDto>>,

    /// Turn port forwarding on (`true`) or off (`false`) for this VM. Absent leaves it untouched. `true` is refused with 403
    /// `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
    pub port_forward: Option<Option<bool>>,

    /// Set to `true` to detach the installation media of a VM installed from
    /// an installer image. Takes effect at the next restart.
    pub remove_install_media: Option<Option<bool>>,

    pub resources: Option<Option<VirtualMachineResourcesPatch>>,

    /// Set to `true` to start the VM, `false` to stop it.
    pub running: Option<Option<bool>>,

    /// User-defined tags.
    pub tags: Option<Option<Vec<String>>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchVirtualMachineCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            boot_disk: None,
            boot_order: None,
            description: None,
            egress: None,
            media: None,
            network_ports: None,
            placement: None,
            port_forward: None,
            remove_install_media: None,
            resources: None,
            running: None,
            tags: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `boot_disk`.
    #[must_use]
    pub fn boot_disk(mut self, boot_disk: impl Into<VirtualMachineBootDiskPatch>) -> Self {
        self.boot_disk = Some(Some(boot_disk.into()));
        self
    }

    /// Sends `boot_disk` as `null`, clearing it.
    #[must_use]
    pub fn clear_boot_disk(mut self) -> Self {
        self.boot_disk = Some(None);
        self
    }

    /// Sets `boot_order`.
    #[must_use]
    pub fn boot_order(mut self, boot_order: impl Into<Vec<String>>) -> Self {
        self.boot_order = Some(Some(boot_order.into()));
        self
    }

    /// Sends `boot_order` as `null`, clearing it.
    #[must_use]
    pub fn clear_boot_order(mut self) -> Self {
        self.boot_order = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
        self
    }

    /// Sets `media`.
    #[must_use]
    pub fn media(mut self, media: impl Into<Vec<VirtualMachineMediaDto>>) -> Self {
        self.media = Some(Some(media.into()));
        self
    }

    /// Sends `media` as `null`, clearing it.
    #[must_use]
    pub fn clear_media(mut self) -> Self {
        self.media = Some(None);
        self
    }

    /// Sets `network_ports`.
    #[must_use]
    pub fn network_ports(mut self, network_ports: impl Into<Vec<VirtualMachinePortDto>>) -> Self {
        self.network_ports = Some(Some(network_ports.into()));
        self
    }

    /// Sends `network_ports` as `null`, clearing it.
    #[must_use]
    pub fn clear_network_ports(mut self) -> Self {
        self.network_ports = Some(None);
        self
    }

    /// Sets `placement`.
    #[must_use]
    pub fn placement(mut self, placement: impl Into<PlacementEditDto>) -> Self {
        self.placement = Some(Some(placement.into()));
        self
    }

    /// Sends `placement` as `null`, clearing it.
    #[must_use]
    pub fn clear_placement(mut self) -> Self {
        self.placement = Some(None);
        self
    }

    /// Sets `port_forward`.
    #[must_use]
    pub fn port_forward(mut self, port_forward: impl Into<bool>) -> Self {
        self.port_forward = Some(Some(port_forward.into()));
        self
    }

    /// Sends `port_forward` as `null`, clearing it.
    #[must_use]
    pub fn clear_port_forward(mut self) -> Self {
        self.port_forward = Some(None);
        self
    }

    /// Sets `remove_install_media`.
    #[must_use]
    pub fn remove_install_media(mut self, remove_install_media: impl Into<bool>) -> Self {
        self.remove_install_media = Some(Some(remove_install_media.into()));
        self
    }

    /// Sends `remove_install_media` as `null`, clearing it.
    #[must_use]
    pub fn clear_remove_install_media(mut self) -> Self {
        self.remove_install_media = Some(None);
        self
    }

    /// Sets `resources`.
    #[must_use]
    pub fn resources(mut self, resources: impl Into<VirtualMachineResourcesPatch>) -> Self {
        self.resources = Some(Some(resources.into()));
        self
    }

    /// Sends `resources` as `null`, clearing it.
    #[must_use]
    pub fn clear_resources(mut self) -> Self {
        self.resources = Some(None);
        self
    }

    /// Sets `running`.
    #[must_use]
    pub fn running(mut self, running: impl Into<bool>) -> Self {
        self.running = Some(Some(running.into()));
        self
    }

    /// Sends `running` as `null`, clearing it.
    #[must_use]
    pub fn clear_running(mut self) -> Self {
        self.running = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchVirtualMachineCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("boot_disk")?;
        let field_1 = fields.nullable("boot_order")?;
        let field_2 = fields.nullable("description")?;
        let field_3 = fields.nullable("egress")?;
        let field_4 = fields.nullable("media")?;
        let field_5 = fields.nullable("network_ports")?;
        let field_6 = fields.nullable("placement")?;
        let field_7 = fields.nullable("port_forward")?;
        let field_8 = fields.nullable("remove_install_media")?;
        let field_9 = fields.nullable("resources")?;
        let field_10 = fields.nullable("running")?;
        let field_11 = fields.nullable("tags")?;
        let field_12 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            boot_disk: field_0,
            boot_order: field_1,
            description: field_2,
            egress: field_3,
            media: field_4,
            network_ports: field_5,
            placement: field_6,
            port_forward: field_7,
            remove_install_media: field_8,
            resources: field_9,
            running: field_10,
            tags: field_11,
            volume_backup: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchVirtualMachineCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "boot_disk", &self.boot_disk)?;
        crate::models::codec::put_some(out, "boot_order", &self.boot_order)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "media", &self.media)?;
        crate::models::codec::put_some(out, "network_ports", &self.network_ports)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "remove_install_media", &self.remove_install_media)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::put_some(out, "running", &self.running)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchVirtualMachineCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchVirtualMachineCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
