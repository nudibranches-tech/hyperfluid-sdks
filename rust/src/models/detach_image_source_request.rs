// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct DetachImageSourceRequest {
    /// `sha256:` digest of the image, pulled in preference to the tag.
    pub image_digest: Option<Option<String>>,

    /// Organization OCI registry secret to pull `image_repository` with.
    pub image_pull_secret: Option<Option<String>>,

    /// Image to run instead of the one the source last resolved, sent with
    /// `image_tag` and/or `image_digest`. Required when the source has not
    /// resolved an image yet.
    pub image_repository: Option<Option<String>>,

    /// Tag of `image_repository`.
    pub image_tag: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DetachImageSourceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            image_digest: None,
            image_pull_secret: None,
            image_repository: None,
            image_tag: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `image_digest`.
    #[must_use]
    pub fn image_digest(mut self, image_digest: impl Into<String>) -> Self {
        self.image_digest = Some(Some(image_digest.into()));
        self
    }

    /// Sends `image_digest` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_digest(mut self) -> Self {
        self.image_digest = Some(None);
        self
    }

    /// Sets `image_pull_secret`.
    #[must_use]
    pub fn image_pull_secret(mut self, image_pull_secret: impl Into<String>) -> Self {
        self.image_pull_secret = Some(Some(image_pull_secret.into()));
        self
    }

    /// Sends `image_pull_secret` as `null`, clearing it.
    #[must_use]
    pub fn clear_image_pull_secret(mut self) -> Self {
        self.image_pull_secret = Some(None);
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
}

impl crate::models::codec::Decode for DetachImageSourceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("image_digest")?;
        let field_1 = fields.nullable("image_pull_secret")?;
        let field_2 = fields.nullable("image_repository")?;
        let field_3 = fields.nullable("image_tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            image_digest: field_0,
            image_pull_secret: field_1,
            image_repository: field_2,
            image_tag: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DetachImageSourceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "image_digest", &self.image_digest)?;
        crate::models::codec::put_some(out, "image_pull_secret", &self.image_pull_secret)?;
        crate::models::codec::put_some(out, "image_repository", &self.image_repository)?;
        crate::models::codec::put_some(out, "image_tag", &self.image_tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DetachImageSourceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DetachImageSourceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
