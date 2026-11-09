// this file is @generated

/// Audit payload for an image a Git source rolled out. Written by the console
/// when it resolves the change, so the actor is the platform (`oauth_id` nil);
/// the person behind it is the commit author, as the provider reports it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppImageSyncedLog {
    pub commit_author: Option<String>,

    pub container_app_id: uuid::Uuid,

    /// Branch, or the tag the pattern selected.
    pub git_ref: Option<String>,

    pub image: String,

    /// Image reference that ran before, `None` for the first sync.
    pub previous_image: Option<String>,

    /// `<provider>:<repository>`.
    pub repository: String,

    /// `<harbor_slug>/<app_slug>`, named `resource_id` so the audit-log API's
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub revision: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppImageSyncedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        container_app_id: uuid::Uuid,
        image: impl Into<String>,
        repository: impl Into<String>,
        resource_id: impl Into<String>,
        revision: impl Into<String>,
    ) -> Self {
        Self {
            commit_author: None,
            container_app_id,
            git_ref: None,
            image: image.into(),
            previous_image: None,
            repository: repository.into(),
            resource_id: resource_id.into(),
            revision: revision.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppImageSyncedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("commit_author")?;
        let field_1 = fields.required("container_app_id")?;
        let field_2 = fields.optional("git_ref")?;
        let field_3 = fields.required("image")?;
        let field_4 = fields.optional("previous_image")?;
        let field_5 = fields.required("repository")?;
        let field_6 = fields.required("resource_id")?;
        let field_7 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            commit_author: field_0,
            container_app_id: field_1,
            git_ref: field_2,
            image: field_3,
            previous_image: field_4,
            repository: field_5,
            resource_id: field_6,
            revision: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppImageSyncedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "commit_author", &self.commit_author)?;
        out.put("container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "git_ref", &self.git_ref)?;
        out.put("image", &self.image)?;
        crate::models::codec::put_some(out, "previous_image", &self.previous_image)?;
        out.put("repository", &self.repository)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppImageSyncedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppImageSyncedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
