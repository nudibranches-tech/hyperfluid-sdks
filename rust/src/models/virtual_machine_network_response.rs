// this file is @generated
use super::{
    virtual_machine_port_dto::VirtualMachinePortDto,
    virtual_machine_service_state::VirtualMachineServiceState,
};

/// The network surface of a virtual machine.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineNetworkResponse {
    /// ClusterIP of the Service, once it is applied.
    pub cluster_ip: Option<String>,

    /// The ports the VM declares. Empty means none is declared: nothing in the
    /// environment is promised to reach the VM.
    pub ports: Vec<VirtualMachinePortDto>,

    /// In-cluster DNS name of the Service, stable across restarts. Absent until
    /// the operator has reported it.
    pub service_host: Option<String>,

    /// Name of the ClusterIP Service in front of the VM (`vm-<name>`); absent
    /// when the VM name is too long to name one.
    pub service_name: Option<String>,

    pub service_state: VirtualMachineServiceState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineNetworkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ports: Vec<VirtualMachinePortDto>,
        service_state: impl Into<VirtualMachineServiceState>,
    ) -> Self {
        Self {
            cluster_ip: None,
            ports,
            service_host: None,
            service_name: None,
            service_state: service_state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineNetworkResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cluster_ip")?;
        let field_1 = fields.required("ports")?;
        let field_2 = fields.optional("service_host")?;
        let field_3 = fields.optional("service_name")?;
        let field_4 = fields.required("service_state")?;
        let rest = fields.rest()?;
        Ok(Self {
            cluster_ip: field_0,
            ports: field_1,
            service_host: field_2,
            service_name: field_3,
            service_state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineNetworkResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cluster_ip", &self.cluster_ip)?;
        out.put("ports", &self.ports)?;
        crate::models::codec::put_some(out, "service_host", &self.service_host)?;
        crate::models::codec::put_some(out, "service_name", &self.service_name)?;
        out.put("service_state", &self.service_state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineNetworkResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineNetworkResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
