// this file is @generated
use super::container_app_volume_usage_dto::ContainerAppVolumeUsageDto;

/// The persistent volumes of a container app, one entry per
/// `spec.persistence` entry in spec order — an app without persistence gets
/// an empty list, not an error.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppVolumesResponse {
    pub resource_id: String,

    pub volumes: Vec<ContainerAppVolumeUsageDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppVolumesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(resource_id: impl Into<String>, volumes: Vec<ContainerAppVolumeUsageDto>) -> Self {
        Self {
            resource_id: resource_id.into(),
            volumes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppVolumesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("resource_id")?;
        let field_1 = fields.required("volumes")?;
        let rest = fields.rest()?;
        Ok(Self {
            resource_id: field_0,
            volumes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppVolumesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("resource_id", &self.resource_id)?;
        out.put("volumes", &self.volumes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppVolumesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppVolumesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
