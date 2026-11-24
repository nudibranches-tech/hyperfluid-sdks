// this file is @generated
use super::virtual_machine_disk_state::VirtualMachineDiskState;

/// One volume attached to a virtual machine.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineDiskDto {
    /// Where the disk shows in the guest, `/dev/disk/by-id/virtio-<serial>`.
    pub guest_path: String,

    pub message: Option<String>,

    /// Why the attachment is in this state, when it has a reason.
    pub reason: Option<String>,

    /// The serial the attachment carries: the guest sees the disk under it.
    pub serial: String,

    pub state: VirtualMachineDiskState,

    /// The volume's console id, once the operator has registered it.
    pub volume_id: Option<uuid::Uuid>,

    /// Name of the volume, unique within the environment.
    pub volume_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineDiskDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        guest_path: impl Into<String>,
        serial: impl Into<String>,
        state: impl Into<VirtualMachineDiskState>,
        volume_name: impl Into<String>,
    ) -> Self {
        Self {
            guest_path: guest_path.into(),
            message: None,
            reason: None,
            serial: serial.into(),
            state: state.into(),
            volume_id: None,
            volume_name: volume_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineDiskDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("guest_path")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.optional("reason")?;
        let field_3 = fields.required("serial")?;
        let field_4 = fields.required("state")?;
        let field_5 = fields.optional("volume_id")?;
        let field_6 = fields.required("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            guest_path: field_0,
            message: field_1,
            reason: field_2,
            serial: field_3,
            state: field_4,
            volume_id: field_5,
            volume_name: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineDiskDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("guest_path", &self.guest_path)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("serial", &self.serial)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "volume_id", &self.volume_id)?;
        out.put("volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineDiskDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineDiskDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
