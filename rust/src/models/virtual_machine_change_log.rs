// this file is @generated
use super::virtual_machine_change_action::VirtualMachineChangeAction;

/// A change of a VM's configuration made through the console.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineChangeLog {
    pub action: VirtualMachineChangeAction,

    /// `<kind>:<console id>`, as `VolumeLifecycleLog.actor`.
    pub actor: String,

    pub after: Option<serde_json::Value>,

    /// The changed fields before the write (`{cpu, memory, disk}`, `{media, bootOrder, bootDisk}`,
    /// `{clipboard, fileTransfer}` with `null` for a flag that was absent).
    pub before: Option<serde_json::Value>,

    pub harbor_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub virtual_machine_id: uuid::Uuid,

    pub virtual_machine_name: String,

    /// The adopting volume of `root_disk_released`.
    pub volume_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineChangeLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<VirtualMachineChangeAction>,
        actor: impl Into<String>,
        harbor_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        virtual_machine_id: uuid::Uuid,
        virtual_machine_name: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            after: None,
            before: None,
            harbor_id,
            organization_id,
            virtual_machine_id,
            virtual_machine_name: virtual_machine_name.into(),
            volume_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineChangeLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.optional("after")?;
        let field_3 = fields.optional("before")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("organization_id")?;
        let field_6 = fields.required("virtual_machine_id")?;
        let field_7 = fields.required("virtual_machine_name")?;
        let field_8 = fields.optional("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            after: field_2,
            before: field_3,
            harbor_id: field_4,
            organization_id: field_5,
            virtual_machine_id: field_6,
            virtual_machine_name: field_7,
            volume_name: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineChangeLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "after", &self.after)?;
        crate::models::codec::put_some(out, "before", &self.before)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        out.put("virtual_machine_name", &self.virtual_machine_name)?;
        crate::models::codec::put_some(out, "volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineChangeLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineChangeLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
