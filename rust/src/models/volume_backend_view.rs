// this file is @generated
use super::{volume_access_mode::VolumeAccessMode, volume_mode::VolumeMode};

/// One backend a tenant may pick.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackendView {
    pub access_modes: Vec<VolumeAccessMode>,

    /// Written by the platform administrator, shown as is.
    pub description: Option<String>,

    pub display_name: String,

    /// The organization's harbors (slugs) the grant restricts the backend
    /// to; `null` means every harbor.
    pub harbors: Option<Vec<String>>,

    pub id: String,

    /// The backend is the `default` below.
    pub is_default: bool,

    /// The operator declared the backend `Ready`. A backend that is not is
    /// listed, but a create naming it is refused.
    pub ready: bool,

    pub volume_modes: Vec<VolumeMode>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackendView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_modes: Vec<VolumeAccessMode>,
        display_name: impl Into<String>,
        id: impl Into<String>,
        is_default: bool,
        ready: bool,
        volume_modes: Vec<VolumeMode>,
    ) -> Self {
        Self {
            access_modes,
            description: None,
            display_name: display_name.into(),
            harbors: None,
            id: id.into(),
            is_default,
            ready,
            volume_modes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackendView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_modes")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.optional("harbors")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("is_default")?;
        let field_6 = fields.required("ready")?;
        let field_7 = fields.required("volume_modes")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_modes: field_0,
            description: field_1,
            display_name: field_2,
            harbors: field_3,
            id: field_4,
            is_default: field_5,
            ready: field_6,
            volume_modes: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackendView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_modes", &self.access_modes)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "harbors", &self.harbors)?;
        out.put("id", &self.id)?;
        out.put("is_default", &self.is_default)?;
        out.put("ready", &self.ready)?;
        out.put("volume_modes", &self.volume_modes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackendView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackendView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
