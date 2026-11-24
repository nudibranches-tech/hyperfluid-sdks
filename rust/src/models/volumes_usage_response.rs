// this file is @generated
use super::volume_fill_dto::VolumeFillDto;

/// Current fill of every volume of an environment.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumesUsageResponse {
    pub harbor_id: uuid::Uuid,

    /// One entry per volume the kubelet reported in the last minutes, by
    /// name. A volume that is absent has no recent figure (not attached, or
    /// its node serves no stats).
    pub volumes: Vec<VolumeFillDto>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumesUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(harbor_id: uuid::Uuid, volumes: Vec<VolumeFillDto>) -> Self {
        Self {
            harbor_id,
            volumes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumesUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("volumes")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            volumes: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumesUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("volumes", &self.volumes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumesUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumesUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
