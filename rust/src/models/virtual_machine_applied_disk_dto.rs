// this file is @generated

/// A data disk the guest booted with.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineAppliedDiskDto {
    pub serial: String,

    pub volume_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineAppliedDiskDto {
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

impl crate::models::codec::Decode for VirtualMachineAppliedDiskDto {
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

impl crate::models::codec::Encode for VirtualMachineAppliedDiskDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("serial", &self.serial)?;
        out.put("volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineAppliedDiskDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineAppliedDiskDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
