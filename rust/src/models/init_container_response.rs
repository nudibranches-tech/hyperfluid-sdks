// this file is @generated

/// One init container, as returned to the UI.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InitContainerResponse {
    pub args: Vec<String>,

    pub command: Vec<String>,

    /// `None` when this init container follows the app's own image.
    pub image_repository: Option<String>,

    pub image_tag: Option<String>,

    pub inherit_env: bool,

    pub mount_persistence: bool,

    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InitContainerResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        args: Vec<String>,
        command: Vec<String>,
        inherit_env: bool,
        mount_persistence: bool,
        name: impl Into<String>,
    ) -> Self {
        Self {
            args,
            command,
            image_repository: None,
            image_tag: None,
            inherit_env,
            mount_persistence,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InitContainerResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("args")?;
        let field_1 = fields.required("command")?;
        let field_2 = fields.optional("image_repository")?;
        let field_3 = fields.optional("image_tag")?;
        let field_4 = fields.required("inherit_env")?;
        let field_5 = fields.required("mount_persistence")?;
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

impl crate::models::codec::Encode for InitContainerResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("args", &self.args)?;
        out.put("command", &self.command)?;
        crate::models::codec::put_some(out, "image_repository", &self.image_repository)?;
        crate::models::codec::put_some(out, "image_tag", &self.image_tag)?;
        out.put("inherit_env", &self.inherit_env)?;
        out.put("mount_persistence", &self.mount_persistence)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InitContainerResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InitContainerResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
