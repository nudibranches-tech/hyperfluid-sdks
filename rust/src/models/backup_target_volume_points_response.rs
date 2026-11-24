// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BackupTargetVolumePointsResponse {
    /// Completed volume restore points kept on this target, of every app and workstation of the
    /// environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in the
    /// bucket.
    pub restorable_points: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BackupTargetVolumePointsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(restorable_points: i32) -> Self {
        Self {
            restorable_points,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BackupTargetVolumePointsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("restorable_points")?;
        let rest = fields.rest()?;
        Ok(Self {
            restorable_points: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BackupTargetVolumePointsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("restorable_points", &self.restorable_points)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BackupTargetVolumePointsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BackupTargetVolumePointsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
