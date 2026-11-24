// this file is @generated
use super::metric_point_dto::MetricPointDto;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineUsageDto {
    /// CPU in use by the guest, in millicores (1000 = one vCPU busy).
    pub cpu_millicores: Vec<MetricPointDto>,

    /// Memory the host holds for the guest (its QEMU working set), in MiB:
    /// the guest memory it has touched, which only grows towards the VM's
    /// memory until the VM restarts.
    pub memory_mib: Vec<MetricPointDto>,

    /// The VM's name, as the VM list shows it.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineUsageDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cpu_millicores: Vec<MetricPointDto>,
        memory_mib: Vec<MetricPointDto>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            cpu_millicores,
            memory_mib,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineUsageDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cpu_millicores")?;
        let field_1 = fields.required("memory_mib")?;
        let field_2 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_millicores: field_0,
            memory_mib: field_1,
            name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineUsageDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cpu_millicores", &self.cpu_millicores)?;
        out.put("memory_mib", &self.memory_mib)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineUsageDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineUsageDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
