// this file is @generated

/// Image a Git source resolved, after merging the file's `[defaults.image]`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResolvedImage {
    pub digest: Option<String>,

    /// Secret Manager name of the `oci_registry_config` secret to pull with.
    pub pull_secret: Option<String>,

    pub repository: String,

    pub tag: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResolvedImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(repository: impl Into<String>) -> Self {
        Self {
            digest: None,
            pull_secret: None,
            repository: repository.into(),
            tag: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResolvedImage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("digest")?;
        let field_1 = fields.optional("pullSecret")?;
        let field_2 = fields.required("repository")?;
        let field_3 = fields.optional("tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            pull_secret: field_1,
            repository: field_2,
            tag: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResolvedImage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "digest", &self.digest)?;
        crate::models::codec::put_some(out, "pullSecret", &self.pull_secret)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::put_some(out, "tag", &self.tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResolvedImage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResolvedImage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
