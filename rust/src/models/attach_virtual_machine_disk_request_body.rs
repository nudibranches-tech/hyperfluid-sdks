// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AttachVirtualMachineDiskRequestBody {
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
            serial: serial.into(),
            volume_name: volume_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AttachVirtualMachineDiskRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("serial")?;
        let field_1 = fields.required("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            serial: field_0,
            volume_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AttachVirtualMachineDiskRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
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
