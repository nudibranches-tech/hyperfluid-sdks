// this file is @generated
use super::resource_requirements_spec::ResourceRequirementsSpec;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateHfKeyValueCacheCrdRequestBody {
    /// Optional description (DB-only).
    pub description: Option<Option<String>>,

    /// Valkey container image. Omit to track the platform default, which is
    /// resolved at reconcile time — do NOT materialise it here, or the value is
    /// persisted into the CRD spec and frozen (see CLAUDE.md).
    pub image: Option<Option<String>>,

    /// Valkey maxmemory setting (e.g. "256mb").
    pub maxmemory: Option<Option<String>>,

    /// Valkey eviction policy.
    pub maxmemory_policy: Option<Option<String>>,

    /// Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    /// with a letter or digit, only letters/digits/hyphens in between.
    pub name: String,

    pub resources: Option<Option<ResourceRequirementsSpec>>,

    /// User-defined tags (DB-only).
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateHfKeyValueCacheCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            description: None,
            image: None,
            maxmemory: None,
            maxmemory_policy: None,
            name: name.into(),
            resources: None,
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

    /// Sets `image`.
    #[must_use]
    pub fn image(mut self, image: impl Into<String>) -> Self {
        self.image = Some(Some(image.into()));
        self
    }

    /// Sends `image` as `null`, clearing it.
    #[must_use]
    pub fn clear_image(mut self) -> Self {
        self.image = Some(None);
        self
    }

    /// Sets `maxmemory`.
    #[must_use]
    pub fn maxmemory(mut self, maxmemory: impl Into<String>) -> Self {
        self.maxmemory = Some(Some(maxmemory.into()));
        self
    }

    /// Sends `maxmemory` as `null`, clearing it.
    #[must_use]
    pub fn clear_maxmemory(mut self) -> Self {
        self.maxmemory = Some(None);
        self
    }

    /// Sets `maxmemory_policy`.
    #[must_use]
    pub fn maxmemory_policy(mut self, maxmemory_policy: impl Into<String>) -> Self {
        self.maxmemory_policy = Some(Some(maxmemory_policy.into()));
        self
    }

    /// Sends `maxmemory_policy` as `null`, clearing it.
    #[must_use]
    pub fn clear_maxmemory_policy(mut self) -> Self {
        self.maxmemory_policy = Some(None);
        self
    }

    /// Sets `resources`.
    #[must_use]
    pub fn resources(mut self, resources: impl Into<ResourceRequirementsSpec>) -> Self {
        self.resources = Some(Some(resources.into()));
        self
    }

    /// Sends `resources` as `null`, clearing it.
    #[must_use]
    pub fn clear_resources(mut self) -> Self {
        self.resources = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateHfKeyValueCacheCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("image")?;
        let field_2 = fields.nullable("maxmemory")?;
        let field_3 = fields.nullable("maxmemory_policy")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.nullable("resources")?;
        let field_6 = fields.optional("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            image: field_1,
            maxmemory: field_2,
            maxmemory_policy: field_3,
            name: field_4,
            resources: field_5,
            tags: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateHfKeyValueCacheCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        crate::models::codec::put_some(out, "maxmemory", &self.maxmemory)?;
        crate::models::codec::put_some(out, "maxmemory_policy", &self.maxmemory_policy)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateHfKeyValueCacheCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateHfKeyValueCacheCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
