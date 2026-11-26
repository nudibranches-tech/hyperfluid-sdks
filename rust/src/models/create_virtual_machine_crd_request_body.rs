// this file is @generated
use super::{
    virtual_machine_port_dto::VirtualMachinePortDto, volume_backup_input::VolumeBackupInput,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateVirtualMachineCrdRequestBody {
    /// Number of vCPUs, e.g. "2".
    pub cpu: String,

    /// Optional description (DB-only).
    pub description: Option<Option<String>>,

    /// Root disk size, e.g. "40Gi".
    pub disk: String,

    /// Object key of an enabled image of that source, from the image catalog.
    pub image_key: String,

    /// Name of the platform image source, from the image catalog.
    pub image_source_ref: String,

    /// Guest memory, e.g. "4Gi".
    pub memory: String,

    /// VM name, used as the CRD metadata.name and, with a `vm-` prefix, as the
    /// name of its in-environment Service. Must be a DNS label of at most 60
    /// characters.
    pub name: String,

    /// The ports the guest serves. Only declared ports are reachable from the
    /// rest of the environment, and the VM gets a stable address
    /// (`vm-<name>`). Absent or empty declares none: the VM is closed to its
    /// environment until ports are declared.
    pub network_ports: Option<Option<Vec<VirtualMachinePortDto>>>,

    /// Turn port forwarding on for this VM (ADR-0062). Absent writes nothing
    /// into the spec, which reads as off. `true` is refused with 403
    /// `PORT_FORWARD_DISABLED` while the platform keeps port forwarding off.
    pub port_forward: Option<Option<bool>>,

    /// Whether the VM should be running after creation.
    pub running: Option<bool>,

    /// User-defined tags (DB-only).
    pub tags: Option<Vec<String>>,

    /// Name of a secret-manager entry holding cloud-init user-data. Consumed
    /// once at first boot, so it cannot be changed afterwards.
    pub user_data_secret_name: Option<Option<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVirtualMachineCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        disk: impl Into<String>,
        image_key: impl Into<String>,
        image_source_ref: impl Into<String>,
        memory: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            cpu: cpu.into(),
            description: None,
            disk: disk.into(),
            image_key: image_key.into(),
            image_source_ref: image_source_ref.into(),
            memory: memory.into(),
            name: name.into(),
            network_ports: None,
            port_forward: None,
            running: None,
            tags: None,
            user_data_secret_name: None,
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

    /// Sets `running`.
    #[must_use]
    pub fn running(mut self, running: impl Into<bool>) -> Self {
        self.running = Some(running.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }

    /// Sets `user_data_secret_name`.
    #[must_use]
    pub fn user_data_secret_name(mut self, user_data_secret_name: impl Into<String>) -> Self {
        self.user_data_secret_name = Some(Some(user_data_secret_name.into()));
        self
    }

    /// Sends `user_data_secret_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_user_data_secret_name(mut self) -> Self {
        self.user_data_secret_name = Some(None);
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

impl crate::models::codec::Decode for CreateVirtualMachineCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("disk")?;
        let field_3 = fields.required("image_key")?;
        let field_4 = fields.required("image_source_ref")?;
        let field_5 = fields.required("memory")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.nullable("network_ports")?;
        let field_8 = fields.nullable("port_forward")?;
        let field_9 = fields.optional("running")?;
        let field_10 = fields.optional("tags")?;
        let field_11 = fields.nullable("user_data_secret_name")?;
        let field_12 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            description: field_1,
            disk: field_2,
            image_key: field_3,
            image_source_ref: field_4,
            memory: field_5,
            name: field_6,
            network_ports: field_7,
            port_forward: field_8,
            running: field_9,
            tags: field_10,
            user_data_secret_name: field_11,
            volume_backup: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVirtualMachineCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("disk", &self.disk)?;
        out.put("image_key", &self.image_key)?;
        out.put("image_source_ref", &self.image_source_ref)?;
        out.put("memory", &self.memory)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "network_ports", &self.network_ports)?;
        crate::models::codec::put_some(out, "port_forward", &self.port_forward)?;
        crate::models::codec::put_some(out, "running", &self.running)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::put_some(out, "user_data_secret_name", &self.user_data_secret_name)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVirtualMachineCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVirtualMachineCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
