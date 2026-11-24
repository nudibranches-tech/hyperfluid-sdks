// this file is @generated
use super::volume_lifecycle_action::VolumeLifecycleAction;

/// Audit payload for a volume lifecycle change made through the console. The
/// virtual machine fields are set for `attached` and `detached` only, the
/// sizes for `created` (`size_gib`) and `resized` (both).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeLifecycleLog {
    pub action: VolumeLifecycleAction,

    /// The principal behind the change as `<kind>:<console id>`
    /// (`user:<uuid>`, `service_account:<uuid>`), the way a service link names
    /// its creator.
    pub actor: String,

    pub harbor_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub previous_size_gib: Option<i32>,

    pub size_gib: Option<i32>,

    pub virtual_machine_id: Option<uuid::Uuid>,

    pub virtual_machine_name: Option<String>,

    pub volume_id: uuid::Uuid,

    pub volume_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeLifecycleLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<VolumeLifecycleAction>,
        actor: impl Into<String>,
        harbor_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        volume_id: uuid::Uuid,
        volume_name: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            harbor_id,
            organization_id,
            previous_size_gib: None,
            size_gib: None,
            virtual_machine_id: None,
            virtual_machine_name: None,
            volume_id,
            volume_name: volume_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeLifecycleLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.optional("previous_size_gib")?;
        let field_5 = fields.optional("size_gib")?;
        let field_6 = fields.optional("virtual_machine_id")?;
        let field_7 = fields.optional("virtual_machine_name")?;
        let field_8 = fields.required("volume_id")?;
        let field_9 = fields.required("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            harbor_id: field_2,
            organization_id: field_3,
            previous_size_gib: field_4,
            size_gib: field_5,
            virtual_machine_id: field_6,
            virtual_machine_name: field_7,
            volume_id: field_8,
            volume_name: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeLifecycleLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "previous_size_gib", &self.previous_size_gib)?;
        crate::models::codec::put_some(out, "size_gib", &self.size_gib)?;
        crate::models::codec::put_some(out, "virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::put_some(out, "virtual_machine_name", &self.virtual_machine_name)?;
        out.put("volume_id", &self.volume_id)?;
        out.put("volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeLifecycleLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeLifecycleLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
