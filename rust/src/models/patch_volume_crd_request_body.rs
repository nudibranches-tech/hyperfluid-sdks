// this file is @generated
use super::volume_backup_input::VolumeBackupInput;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchVolumeCrdRequestBody {
    /// The new description, at most 500 characters. An empty string clears it.
    pub description: Option<Option<String>>,

    /// The new size in GiB. A volume can only grow, and only when its storage
    /// class supports expansion.
    pub size_gib: Option<Option<i32>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchVolumeCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            size_gib: None,
            volume_backup: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `size_gib`.
    #[must_use]
    pub fn size_gib(mut self, size_gib: impl Into<i32>) -> Self {
        self.size_gib = Some(Some(size_gib.into()));
        self
    }

    /// Sends `size_gib` as `null`, clearing it.
    #[must_use]
    pub fn clear_size_gib(mut self) -> Self {
        self.size_gib = Some(None);
        self
    }

    /// Sets `volume_backup`.
    #[must_use]
    pub fn volume_backup(mut self, volume_backup: impl Into<VolumeBackupInput>) -> Self {
        self.volume_backup = Some(Some(volume_backup.into()));
        self
    }

    /// Sends `volume_backup` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backup(mut self) -> Self {
        self.volume_backup = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchVolumeCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("size_gib")?;
        let field_2 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            size_gib: field_1,
            volume_backup: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchVolumeCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "size_gib", &self.size_gib)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchVolumeCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchVolumeCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
