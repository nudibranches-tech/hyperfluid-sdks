// this file is @generated
use super::virtual_machine_port_protocol::VirtualMachinePortProtocol;

/// One port a virtual machine serves.
#[derive(Clone, Debug, PartialEq)]
pub struct VirtualMachinePortDto {
    /// Port the guest listens on.
    pub container_port: i32,

    /// Name of the port, unique within the VM, e.g. `ssh`.
    pub name: String,

    pub protocol: Option<VirtualMachinePortProtocol>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachinePortDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(container_port: i32, name: impl Into<String>) -> Self {
        Self {
            container_port,
            name: name.into(),
            protocol: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `protocol`.
    #[must_use]
    pub fn protocol(mut self, protocol: impl Into<VirtualMachinePortProtocol>) -> Self {
        self.protocol = Some(protocol.into());
        self
    }
}

impl crate::models::codec::Decode for VirtualMachinePortDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("container_port")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("protocol")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_port: field_0,
            name: field_1,
            protocol: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachinePortDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("container_port", &self.container_port)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "protocol", &self.protocol)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachinePortDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachinePortDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
