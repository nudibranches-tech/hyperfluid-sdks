// this file is @generated

/// `POST /volume-backups`.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateVolumeBackupRequest {
    /// The volume to back up now.
    pub claim_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVolumeBackupRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(claim_name: impl Into<String>) -> Self {
        Self {
            claim_name: claim_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateVolumeBackupRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("claim_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            claim_name: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVolumeBackupRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("claim_name", &self.claim_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVolumeBackupRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVolumeBackupRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
