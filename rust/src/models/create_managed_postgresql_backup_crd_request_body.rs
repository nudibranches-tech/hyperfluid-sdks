// this file is @generated
use super::backup_target_instance::BackupTargetInstance;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CreateManagedPostgresqlBackupCrdRequestBody {
    pub target: Option<BackupTargetInstance>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateManagedPostgresqlBackupCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            target: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `target`.
    #[must_use]
    pub fn target(mut self, target: impl Into<BackupTargetInstance>) -> Self {
        self.target = Some(target.into());
        self
    }
}

impl crate::models::codec::Decode for CreateManagedPostgresqlBackupCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            target: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateManagedPostgresqlBackupCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateManagedPostgresqlBackupCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateManagedPostgresqlBackupCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
