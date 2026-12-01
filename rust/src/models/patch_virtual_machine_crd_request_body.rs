// this file is @generated
use super::{
    placement_edit_dto::PlacementEditDto, virtual_machine_port_dto::VirtualMachinePortDto,
    volume_backup_input::VolumeBackupInput,
};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchVirtualMachineCrdRequestBody {
    /// Optional description (DB-only, not stored in CRD).
    pub description: Option<Option<String>>,

    /// The ports the guest serves, replacing the declared ones. Only declared
    /// ports are reachable from the rest of the environment. Absent leaves the
    /// declaration untouched; an empty list closes every port. Takes effect
    /// within seconds, without a restart.
    pub network_ports: Option<Option<Vec<VirtualMachinePortDto>>>,

    pub placement: Option<Option<PlacementEditDto>>,

    /// Turn port forwarding on (`true`) or off (`false`) for this VM
    /// (ADR-0062). Absent leaves it untouched. `true` is refused with 403
    /// `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
    pub port_forward: Option<Option<bool>>,

    /// Set to `true` to detach the installation media of a VM installed from
    /// an installer image. Takes effect at the next restart.
    pub remove_install_media: Option<Option<bool>>,

    /// Set to `true` to start the VM, `false` to stop it.
    pub running: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in CRD).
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
            description: None,
            network_ports: None,
            placement: None,
            port_forward: None,
            remove_install_media: None,
            running: None,
            tags: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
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
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("network_ports")?;
        let field_2 = fields.nullable("placement")?;
        let field_3 = fields.nullable("port_forward")?;
        let field_4 = fields.nullable("remove_install_media")?;
        let field_5 = fields.nullable("running")?;
        let field_6 = fields.nullable("tags")?;
        let field_7 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            network_ports: field_1,
            placement: field_2,
            port_forward: field_3,
            remove_install_media: field_4,
            running: field_5,
            tags: field_6,
            volume_backup: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchVirtualMachineCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "network_ports", &self.network_ports)?;
        crate::models::codec::put_some(out, "placement", &self.placement)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "remove_install_media", &self.remove_install_media)?;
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
