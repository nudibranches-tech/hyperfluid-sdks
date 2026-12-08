// this file is @generated
use super::disk_apply_mode::DiskApplyMode;

#[derive(Clone, Debug, PartialEq)]
pub struct AttachVirtualMachineDiskRequestBody {
    pub apply: Option<Option<DiskApplyMode>>,

    /// Why the disk of a desktop that is not yours is changed (1 to 500
    /// characters). Required when the virtual machine is a desktop and the
    /// caller is not its owner, where the change is break-glass (ADR-0078,
    /// C-BG-1) and is audited with it; ignored otherwise.
    pub reason: Option<Option<String>>,

    /// What the guest finds the disk by, `/dev/disk/by-id/virtio-<serial>`:
    /// 1 to 20 characters of letters, digits, `_`, `.`, `+` and `-`, unique on
    /// the virtual machine. It belongs to the attachment, not to the volume.
    pub serial: String,

    /// Name of a volume of the virtual machine's environment.
    pub volume_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AttachVirtualMachineDiskRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(serial: impl Into<String>, volume_name: impl Into<String>) -> Self {
        Self {
            apply: None,
            reason: None,
            serial: serial.into(),
            volume_name: volume_name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `apply`.
    #[must_use]
    pub fn apply(mut self, apply: impl Into<DiskApplyMode>) -> Self {
        self.apply = Some(Some(apply.into()));
        self
    }

    /// Sends `apply` as `null`, clearing it.
    #[must_use]
    pub fn clear_apply(mut self) -> Self {
        self.apply = Some(None);
        self
    }

    /// Sets `reason`.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(Some(reason.into()));
        self
    }

    /// Sends `reason` as `null`, clearing it.
    #[must_use]
    pub fn clear_reason(mut self) -> Self {
        self.reason = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AttachVirtualMachineDiskRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("apply")?;
        let field_1 = fields.nullable("reason")?;
        let field_2 = fields.required("serial")?;
        let field_3 = fields.required("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            apply: field_0,
            reason: field_1,
            serial: field_2,
            volume_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AttachVirtualMachineDiskRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "apply", &self.apply)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("serial", &self.serial)?;
        out.put("volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AttachVirtualMachineDiskRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AttachVirtualMachineDiskRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
