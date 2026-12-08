// this file is @generated

/// The boot disk a PATCH asks for.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct VirtualMachineBootDiskPatch {
    /// A volume of the virtual machine's environment, or `null` for the
    /// built-in root disk.
    pub volume_name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineBootDiskPatch {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            volume_name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `volume_name`.
    #[must_use]
    pub fn volume_name(mut self, volume_name: impl Into<String>) -> Self {
        self.volume_name = Some(Some(volume_name.into()));
        self
    }

    /// Sends `volume_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_name(mut self) -> Self {
        self.volume_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for VirtualMachineBootDiskPatch {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            volume_name: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineBootDiskPatch {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineBootDiskPatch {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineBootDiskPatch {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
