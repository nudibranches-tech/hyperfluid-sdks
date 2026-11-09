// this file is @generated

/// A filesystem patch the agent applied; lists the changed files.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MessagePartPatchVariant {
    pub files: Vec<String>,

    /// opencode part id (`prt_...`); see `Text::id`.
    pub id: Option<String>,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MessagePartPatchVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(files: Vec<String>) -> Self {
        Self {
            files,
            id: None,
            kind: "patch".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MessagePartPatchVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("files")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            files: field_0,
            id: field_1,
            kind: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MessagePartPatchVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("files", &self.files)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MessagePartPatchVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MessagePartPatchVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
