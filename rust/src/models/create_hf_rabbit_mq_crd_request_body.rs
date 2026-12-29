// this file is @generated
use super::{
    rabbit_mq_plugin::RabbitMqPlugin, resource_requirements_spec::ResourceRequirementsSpec,
    workload_egress::WorkloadEgress,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateHfRabbitMqCrdRequestBody {
    /// Optional description.
    pub description: Option<Option<String>>,

    pub egress: Option<Option<WorkloadEgress>>,

    /// RabbitMQ container image. Omit to use the platform's image, and to follow it when it
    /// changes.
    pub image: Option<Option<String>>,

    /// Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    /// with a letter or digit, only letters/digits/hyphens in between.
    pub name: String,

    /// Optional plugins to enable, from the fixed allowlist.
    pub plugins: Option<Option<Vec<RabbitMqPlugin>>>,

    /// Number of broker nodes: 1, 3 or 5. Omit to use the platform default, and to follow it when
    /// it changes.
    pub replicas: Option<Option<i32>>,

    pub resources: Option<Option<ResourceRequirementsSpec>>,

    /// Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit
    /// to track the platform default.
    pub storage: Option<Option<String>>,

    /// User-defined tags.
    pub tags: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateHfRabbitMqCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            description: None,
            egress: None,
            image: None,
            name: name.into(),
            plugins: None,
            replicas: None,
            resources: None,
            storage: None,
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

    /// Sets `egress`.
    #[must_use]
    pub fn egress(mut self, egress: impl Into<WorkloadEgress>) -> Self {
        self.egress = Some(Some(egress.into()));
        self
    }

    /// Sends `egress` as `null`, clearing it.
    #[must_use]
    pub fn clear_egress(mut self) -> Self {
        self.egress = Some(None);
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

    /// Sets `plugins`.
    #[must_use]
    pub fn plugins(mut self, plugins: impl Into<Vec<RabbitMqPlugin>>) -> Self {
        self.plugins = Some(Some(plugins.into()));
        self
    }

    /// Sends `plugins` as `null`, clearing it.
    #[must_use]
    pub fn clear_plugins(mut self) -> Self {
        self.plugins = Some(None);
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(Some(replicas.into()));
        self
    }

    /// Sends `replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_replicas(mut self) -> Self {
        self.replicas = Some(None);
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

    /// Sets `storage`.
    #[must_use]
    pub fn storage(mut self, storage: impl Into<String>) -> Self {
        self.storage = Some(Some(storage.into()));
        self
    }

    /// Sends `storage` as `null`, clearing it.
    #[must_use]
    pub fn clear_storage(mut self) -> Self {
        self.storage = Some(None);
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateHfRabbitMqCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("egress")?;
        let field_2 = fields.nullable("image")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.nullable("plugins")?;
        let field_5 = fields.nullable("replicas")?;
        let field_6 = fields.nullable("resources")?;
        let field_7 = fields.nullable("storage")?;
        let field_8 = fields.optional("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            egress: field_1,
            image: field_2,
            name: field_3,
            plugins: field_4,
            replicas: field_5,
            resources: field_6,
            storage: field_7,
            tags: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateHfRabbitMqCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "plugins", &self.plugins)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        crate::models::codec::put_some(out, "storage", &self.storage)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateHfRabbitMqCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateHfRabbitMqCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
