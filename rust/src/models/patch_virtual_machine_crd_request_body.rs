// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchVirtualMachineCrdRequestBody {
    /// Optional description (DB-only, not stored in CRD).
    pub description: Option<Option<String>>,

    /// Set to `true` to detach the installation media of a VM installed from
    /// an installer image. Takes effect at the next restart.
    pub remove_install_media: Option<Option<bool>>,

    /// Set to `true` to start the VM, `false` to stop it.
    pub running: Option<Option<bool>>,

    /// User-defined tags (DB-only, not stored in CRD).
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchVirtualMachineCrdRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            remove_install_media: None,
            running: None,
            tags: None,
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

    /// Sets `remove_install_media`.
    #[must_use]
    pub fn remove_install_media(mut self, remove_install_media: impl Into<bool>) -> Self {
        self.remove_install_media = Some(Some(remove_install_media.into()));
        self
    }

    /// Sends `remove_install_media` as `null`, clearing it.
    #[must_use]
    pub fn clear_remove_install_media(mut self) -> Self {
        self.remove_install_media = Some(None);
        self
    }

    /// Sets `running`.
    #[must_use]
    pub fn running(mut self, running: impl Into<bool>) -> Self {
        self.running = Some(Some(running.into()));
        self
    }

    /// Sends `running` as `null`, clearing it.
    #[must_use]
    pub fn clear_running(mut self) -> Self {
        self.running = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchVirtualMachineCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("remove_install_media")?;
        let field_2 = fields.nullable("running")?;
        let field_3 = fields.nullable("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            remove_install_media: field_1,
            running: field_2,
            tags: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchVirtualMachineCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "remove_install_media", &self.remove_install_media)?;
        crate::models::codec::put_some(out, "running", &self.running)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchVirtualMachineCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchVirtualMachineCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
