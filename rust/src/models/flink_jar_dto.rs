// this file is @generated

/// A jar of the harbor's artifact store.
#[derive(Clone, Debug, PartialEq)]
pub struct FlinkJarDto {
    pub args: Option<Vec<String>>,

    pub artifact_id: uuid::Uuid,

    pub entry_class: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJarDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(artifact_id: uuid::Uuid) -> Self {
        Self {
            args: None,
            artifact_id,
            entry_class: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `args`.
    #[must_use]
    pub fn args(mut self, args: impl Into<Vec<String>>) -> Self {
        self.args = Some(args.into());
        self
    }

    /// Sets `entry_class`.
    #[must_use]
    pub fn entry_class(mut self, entry_class: impl Into<String>) -> Self {
        self.entry_class = Some(entry_class.into());
        self
    }
}

impl crate::models::codec::Decode for FlinkJarDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("args")?;
        let field_1 = fields.required("artifact_id")?;
        let field_2 = fields.optional("entry_class")?;
        let rest = fields.rest()?;
        Ok(Self {
            args: field_0,
            artifact_id: field_1,
            entry_class: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJarDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "args", &self.args)?;
        out.put("artifact_id", &self.artifact_id)?;
        crate::models::codec::put_some(out, "entry_class", &self.entry_class)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJarDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJarDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
