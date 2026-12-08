// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ReleaseRootDiskRequestBody {
    /// Optional description of the volume, at most 500 characters.
    pub description: Option<Option<String>>,

    /// Name of the volume the root disk becomes: a lowercase DNS-1123 label of
    /// 1 to 57 characters, unique in the environment, not starting with `vm-`
    /// or `hfvol-`.
    pub volume_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReleaseRootDiskRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(volume_name: impl Into<String>) -> Self {
        Self {
            description: None,
            volume_name: volume_name.into(),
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
}

impl crate::models::codec::Decode for ReleaseRootDiskRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.required("volume_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            volume_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReleaseRootDiskRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("volume_name", &self.volume_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReleaseRootDiskRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReleaseRootDiskRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
