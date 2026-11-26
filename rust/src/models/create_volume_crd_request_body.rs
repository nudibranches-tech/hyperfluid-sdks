// this file is @generated
use super::volume_backup_input::VolumeBackupInput;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateVolumeCrdRequestBody {
    /// Optional description, at most 500 characters.
    pub description: Option<Option<String>>,

    /// Volume name, the `HfVolume`'s `metadata.name`: a lowercase DNS-1123
    /// label of 1 to 57 characters, so that `hfvol-<name>` still fits a
    /// Kubernetes name. Unique in the environment.
    pub name: String,

    /// Size in GiB, 1 to 65536. A volume can only grow afterwards.
    pub size_gib: i32,

    /// The volume backend to place the volume on. Absent lets the platform
    /// choose (the environment, organization or platform default).
    pub volume_backend: Option<Option<String>>,

    pub volume_backup: Option<Option<VolumeBackupInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateVolumeCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, size_gib: i32) -> Self {
        Self {
            description: None,
            name: name.into(),
            size_gib,
            volume_backend: None,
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

    /// Sets `volume_backend`.
    #[must_use]
    pub fn volume_backend(mut self, volume_backend: impl Into<String>) -> Self {
        self.volume_backend = Some(Some(volume_backend.into()));
        self
    }

    /// Sends `volume_backend` as `null`, clearing it.
    #[must_use]
    pub fn clear_volume_backend(mut self) -> Self {
        self.volume_backend = Some(None);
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

impl crate::models::codec::Decode for CreateVolumeCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("size_gib")?;
        let field_3 = fields.nullable("volume_backend")?;
        let field_4 = fields.nullable("volume_backup")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            name: field_1,
            size_gib: field_2,
            volume_backend: field_3,
            volume_backup: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateVolumeCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("size_gib", &self.size_gib)?;
        crate::models::codec::put_some(out, "volume_backend", &self.volume_backend)?;
        crate::models::codec::put_some(out, "volume_backup", &self.volume_backup)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateVolumeCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateVolumeCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
