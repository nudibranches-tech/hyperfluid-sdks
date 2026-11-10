// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct TestImagePullRequestBody {
    /// Optional secret-manager entry name with OCI credentials. Omit for public images.
    pub image_pull_secret: Option<Option<String>>,

    /// Image repository, e.g. `ghcr.io/my-org/my-app`.
    pub image_repository: String,

    /// Image tag, e.g. `1.2.3` or `latest`.
    pub image_tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestImagePullRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(image_repository: impl Into<String>, image_tag: impl Into<String>) -> Self {
        Self {
            image_pull_secret: None,
            image_repository: image_repository.into(),
            image_tag: image_tag.into(),
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for TestImagePullRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("image_pull_secret")?;
        let field_1 = fields.required("image_repository")?;
        let field_2 = fields.required("image_tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            image_pull_secret: field_0,
            image_repository: field_1,
            image_tag: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestImagePullRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "image_pull_secret", &self.image_pull_secret)?;
        out.put("image_repository", &self.image_repository)?;
        out.put("image_tag", &self.image_tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestImagePullRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestImagePullRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
