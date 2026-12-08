// this file is @generated

/// The hardware a PATCH changes; an absent field keeps the spec's value.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct VirtualMachineResourcesPatch {
    /// Whole vCPUs, e.g. `"4"`.
    pub cpu: Option<Option<String>>,

    /// Root disk size, e.g. `"80Gi"`; never below the size the guest booted with.
    pub disk: Option<Option<String>>,

    /// Guest memory, e.g. `"8Gi"` (`Ki`, `Mi`, `Gi`, `Ti`).
    pub memory: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineResourcesPatch {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu: None,
            disk: None,
            memory: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `cpu`.
    #[must_use]
    pub fn cpu(mut self, cpu: impl Into<String>) -> Self {
        self.cpu = Some(Some(cpu.into()));
        self
    }

    /// Sends `cpu` as `null`, clearing it.
    #[must_use]
    pub fn clear_cpu(mut self) -> Self {
        self.cpu = Some(None);
        self
    }

    /// Sets `disk`.
    #[must_use]
    pub fn disk(mut self, disk: impl Into<String>) -> Self {
        self.disk = Some(Some(disk.into()));
        self
    }

    /// Sends `disk` as `null`, clearing it.
    #[must_use]
    pub fn clear_disk(mut self) -> Self {
        self.disk = Some(None);
        self
    }

    /// Sets `memory`.
    #[must_use]
    pub fn memory(mut self, memory: impl Into<String>) -> Self {
        self.memory = Some(Some(memory.into()));
        self
    }

    /// Sends `memory` as `null`, clearing it.
    #[must_use]
    pub fn clear_memory(mut self) -> Self {
        self.memory = Some(None);
        self
    }
}

impl crate::models::codec::Decode for VirtualMachineResourcesPatch {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("cpu")?;
        let field_1 = fields.nullable("disk")?;
        let field_2 = fields.nullable("memory")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu: field_0,
            disk: field_1,
            memory: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineResourcesPatch {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu", &self.cpu)?;
        crate::models::codec::put_some(out, "disk", &self.disk)?;
        crate::models::codec::put_some(out, "memory", &self.memory)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineResourcesPatch {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineResourcesPatch {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
