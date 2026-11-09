// this file is @generated

/// One init container: runs to completion before the app's main container
/// starts.
#[derive(Clone, Debug, PartialEq)]
pub struct InitContainerInput {
    /// Arguments passed to the entrypoint.
    pub args: Option<Vec<String>>,

    /// Entrypoint. Overrides the image ENTRYPOINT when non-empty.
    pub command: Option<Vec<String>>,

    /// Image repository. Omit along with `image_tag` to run the app's own
    /// image, the common case for a setup step that reuses the app's own
    /// binary/CLI.
    pub image_repository: Option<Option<String>>,

    /// Image tag. Must be set together with `image_repository`.
    pub image_tag: Option<Option<String>>,

    /// Inherit the app's resolved environment (plain + secret-backed).
    /// Defaults to true.
    pub inherit_env: Option<bool>,

    /// Mount the app's persistent volumes at their declared paths. Defaults
    /// to true.
    pub mount_persistence: Option<bool>,

    /// Name: DNS-1123 label, unique within the app, and distinct from the
    /// app's own container name.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InitContainerInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            args: None,
            command: None,
            image_repository: None,
            image_tag: None,
            inherit_env: None,
            mount_persistence: None,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `args`.
    #[must_use]
    pub fn args(mut self, args: impl Into<Vec<String>>) -> Self {
        self.args = Some(args.into());
        self
    }

    /// Sets `command`.
    #[must_use]
    pub fn command(mut self, command: impl Into<Vec<String>>) -> Self {
        self.command = Some(command.into());
        self
    }

    /// Sets `image_repository`.
    #[must_use]
    pub fn image_repository(mut self, image_repository: impl Into<String>) -> Self {
        self.image_repository = Some(Some(image_repository.into()));
        self
    }

    /// Sends `image_repository` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_repository(mut self) -> Self {
        self.image_repository = Some(None);
        self
    }

    /// Sets `image_tag`.
    #[must_use]
    pub fn image_tag(mut self, image_tag: impl Into<String>) -> Self {
        self.image_tag = Some(Some(image_tag.into()));
        self
    }

    /// Sends `image_tag` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_tag(mut self) -> Self {
        self.image_tag = Some(None);
        self
    }

    /// Sets `inherit_env`.
    #[must_use]
    pub fn inherit_env(mut self, inherit_env: impl Into<bool>) -> Self {
        self.inherit_env = Some(inherit_env.into());
        self
    }

    /// Sets `mount_persistence`.
    #[must_use]
    pub fn mount_persistence(mut self, mount_persistence: impl Into<bool>) -> Self {
        self.mount_persistence = Some(mount_persistence.into());
        self
    }
}

impl crate::models::codec::Decode for InitContainerInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("args")?;
        let field_1 = fields.optional("command")?;
        let field_2 = fields.nullable("image_repository")?;
        let field_3 = fields.nullable("image_tag")?;
        let field_4 = fields.optional("inherit_env")?;
        let field_5 = fields.optional("mount_persistence")?;
        let field_6 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            args: field_0,
            command: field_1,
            image_repository: field_2,
            image_tag: field_3,
            inherit_env: field_4,
            mount_persistence: field_5,
            name: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InitContainerInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "args", &self.args)?;
        crate::models::codec::put_some(out, "command", &self.command)?;
        crate::models::codec::put_some(out, "image_repository", &self.image_repository)?;
        crate::models::codec::put_some(out, "image_tag", &self.image_tag)?;
        crate::models::codec::put_some(out, "inherit_env", &self.inherit_env)?;
        crate::models::codec::put_some(out, "mount_persistence", &self.mount_persistence)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InitContainerInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InitContainerInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
