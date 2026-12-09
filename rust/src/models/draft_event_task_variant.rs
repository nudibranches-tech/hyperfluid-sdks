// this file is @generated

/// A Task of the Plan being written.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventTaskVariant {
    pub depends_on: Vec<String>,

    /// `ai` for a Task the Builder runs.
    pub executor: String,

    pub key: String,

    pub node: String,

    pub title: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventTaskVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        depends_on: Vec<String>,
        executor: impl Into<String>,
        key: impl Into<String>,
        node: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            depends_on,
            executor: executor.into(),
            key: key.into(),
            node: node.into(),
            title: title.into(),
            r#type: "task".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventTaskVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("depends_on")?;
        let field_1 = fields.required("executor")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("node")?;
        let field_4 = fields.required("title")?;
        let field_5 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            depends_on: field_0,
            executor: field_1,
            key: field_2,
            node: field_3,
            title: field_4,
            r#type: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventTaskVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("depends_on", &self.depends_on)?;
        out.put("executor", &self.executor)?;
        out.put("key", &self.key)?;
        out.put("node", &self.node)?;
        out.put("title", &self.title)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventTaskVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventTaskVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
