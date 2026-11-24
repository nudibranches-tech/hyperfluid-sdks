// this file is @generated
use super::hf_volume_attachment_state::HfVolumeAttachmentState;

/// The virtual machine that holds a volume.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeAttachmentDto {
    pub state: HfVolumeAttachmentState,

    pub virtual_machine_id: Option<uuid::Uuid>,

    pub virtual_machine_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeAttachmentDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        state: impl Into<HfVolumeAttachmentState>,
        virtual_machine_name: impl Into<String>,
    ) -> Self {
        Self {
            state: state.into(),
            virtual_machine_id: None,
            virtual_machine_name: virtual_machine_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeAttachmentDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("state")?;
        let field_1 = fields.optional("virtual_machine_id")?;
        let field_2 = fields.required("virtual_machine_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            state: field_0,
            virtual_machine_id: field_1,
            virtual_machine_name: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeAttachmentDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "virtual_machine_id", &self.virtual_machine_id)?;
        out.put("virtual_machine_name", &self.virtual_machine_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeAttachmentDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeAttachmentDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
