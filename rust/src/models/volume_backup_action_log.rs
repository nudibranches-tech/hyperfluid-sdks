// this file is @generated

/// Audit payload for a volume backup action that gives up data: a restore's hold released, or an
/// app or workstation deleted without its final point. The actor is the enclosing request's
/// `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackupActionLog {
    /// `release_restore_hold` or `skip_final_backup`.
    pub action: String,

    pub harbor_id: uuid::Uuid,

    /// `VolumeRestore`, `ContainerApp` or `DevWorkstation`.
    pub resource_kind: String,

    pub resource_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackupActionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        harbor_id: uuid::Uuid,
        resource_kind: impl Into<String>,
        resource_name: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            harbor_id,
            resource_kind: resource_kind.into(),
            resource_name: resource_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackupActionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("resource_kind")?;
        let field_3 = fields.required("resource_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            harbor_id: field_1,
            resource_kind: field_2,
            resource_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackupActionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("resource_kind", &self.resource_kind)?;
        out.put("resource_name", &self.resource_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackupActionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackupActionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
