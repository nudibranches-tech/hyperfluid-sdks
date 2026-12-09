// this file is @generated

/// A volume of the app, as read from it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunningVolume {
    /// Whether anything backs the volume up. A container-app volume has no backup today: always
    /// false, shown as "Backups: none".
    pub backups: bool,

    pub mount_path: String,

    pub name: String,

    pub size: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunningVolume {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backups: bool,
        mount_path: impl Into<String>,
        name: impl Into<String>,
        size: impl Into<String>,
    ) -> Self {
        Self {
            backups,
            mount_path: mount_path.into(),
            name: name.into(),
            size: size.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunningVolume {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backups")?;
        let field_1 = fields.required("mount_path")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("size")?;
        let rest = fields.rest()?;
        Ok(Self {
            backups: field_0,
            mount_path: field_1,
            name: field_2,
            size: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunningVolume {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backups", &self.backups)?;
        out.put("mount_path", &self.mount_path)?;
        out.put("name", &self.name)?;
        out.put("size", &self.size)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunningVolume {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunningVolume {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
