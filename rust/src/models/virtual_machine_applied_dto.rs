// this file is @generated
use super::{
    virtual_machine_applied_disk_dto::VirtualMachineAppliedDiskDto,
    virtual_machine_media_dto::VirtualMachineMediaDto,
};

/// The configuration the guest booted with (ADR-0079 §C8), as the operator
/// mirrors it in the CR's `status.applied`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineAppliedDto {
    /// The volume the guest booted from instead of its root disk.
    pub boot_disk: Option<String>,

    pub boot_order: Option<Vec<String>>,

    pub cpu: String,

    pub disk: String,

    pub disks: Vec<VirtualMachineAppliedDiskDto>,

    /// Installer images only: whether the installation media is still
    /// attached to the running guest.
    pub installer_attached: Option<bool>,

    pub media: Vec<VirtualMachineMediaDto>,

    pub memory: String,

    pub root_disk_released: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineAppliedDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu: impl Into<String>,
        disk: impl Into<String>,
        disks: Vec<VirtualMachineAppliedDiskDto>,
        media: Vec<VirtualMachineMediaDto>,
        memory: impl Into<String>,
        root_disk_released: bool,
    ) -> Self {
        Self {
            boot_disk: None,
            boot_order: None,
            cpu: cpu.into(),
            disk: disk.into(),
            disks,
            installer_attached: None,
            media,
            memory: memory.into(),
            root_disk_released,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineAppliedDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("boot_disk")?;
        let field_1 = fields.optional("boot_order")?;
        let field_2 = fields.required("cpu")?;
        let field_3 = fields.required("disk")?;
        let field_4 = fields.required("disks")?;
        let field_5 = fields.optional("installer_attached")?;
        let field_6 = fields.required("media")?;
        let field_7 = fields.required("memory")?;
        let field_8 = fields.required("root_disk_released")?;
        let rest = fields.rest()?;
        Ok(Self {
            boot_disk: field_0,
            boot_order: field_1,
            cpu: field_2,
            disk: field_3,
            disks: field_4,
            installer_attached: field_5,
            media: field_6,
            memory: field_7,
            root_disk_released: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineAppliedDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "boot_disk", &self.boot_disk)?;
        crate::models::codec::put_some(out, "boot_order", &self.boot_order)?;
        out.put("cpu", &self.cpu)?;
        out.put("disk", &self.disk)?;
        out.put("disks", &self.disks)?;
        crate::models::codec::put_some(out, "installer_attached", &self.installer_attached)?;
        out.put("media", &self.media)?;
        out.put("memory", &self.memory)?;
        out.put("root_disk_released", &self.root_disk_released)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineAppliedDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineAppliedDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
