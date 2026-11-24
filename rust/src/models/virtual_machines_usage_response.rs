// this file is @generated
use super::virtual_machine_usage_dto::VirtualMachineUsageDto;

/// Usage of every virtual machine of an environment over a range.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachinesUsageResponse {
    pub harbor_id: uuid::Uuid,

    /// Wire form of the range (`"24h"`, …).
    pub range: String,

    /// One entry per VM that ran during the range, by name. A VM stopped all
    /// along, or whose metrics are not collected yet, is absent.
    pub virtual_machines: Vec<VirtualMachineUsageDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachinesUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        range: impl Into<String>,
        virtual_machines: Vec<VirtualMachineUsageDto>,
    ) -> Self {
        Self {
            harbor_id,
            range: range.into(),
            virtual_machines,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachinesUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("range")?;
        let field_2 = fields.required("virtual_machines")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            range: field_1,
            virtual_machines: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachinesUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("range", &self.range)?;
        out.put("virtual_machines", &self.virtual_machines)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachinesUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachinesUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
