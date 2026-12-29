// this file is @generated
use super::app_instance_custom_domain::AppInstanceCustomDomain;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateAppInstanceCrdRequestBody {
    /// Custom domains to attach at install time, each to the template's public
    /// ContainerApp (a `ContainerApp` component declaring `network.host`) it
    /// names. Optional, at most 8.
    pub custom_domains: Option<Vec<AppInstanceCustomDomain>>,

    /// Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
    /// Validation against the declared parameter schema happens in the platform.
    pub parameters: Option<serde_json::Value>,

    /// DNS-1123 slug, also the initial display name (override later via
    /// `PATCH .../app-instances/{slug}`).
    pub slug: String,

    /// Tags on the installed app, under the platform tag rule. Absent stores none.
    pub tags: Option<Vec<String>>,

    /// Name of the `AppTemplate` to instantiate.
    pub template_name: String,

    /// Semver version declared in `AppTemplate.spec.metadata.version`.
    pub template_version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateAppInstanceCrdRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        slug: impl Into<String>,
        template_name: impl Into<String>,
        template_version: impl Into<String>,
    ) -> Self {
        Self {
            custom_domains: None,
            parameters: None,
            slug: slug.into(),
            tags: None,
            template_name: template_name.into(),
            template_version: template_version.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `custom_domains`.
    #[must_use]
    pub fn custom_domains(
        mut self,
        custom_domains: impl Into<Vec<AppInstanceCustomDomain>>,
    ) -> Self {
        self.custom_domains = Some(custom_domains.into());
        self
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(mut self, parameters: impl Into<serde_json::Value>) -> Self {
        self.parameters = Some(parameters.into());
        self
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(tags.into());
        self
    }
}

impl crate::models::codec::Decode for CreateAppInstanceCrdRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("custom_domains")?;
        let field_1 = fields.optional("parameters")?;
        let field_2 = fields.required("slug")?;
        let field_3 = fields.optional("tags")?;
        let field_4 = fields.required("template_name")?;
        let field_5 = fields.required("template_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            custom_domains: field_0,
            parameters: field_1,
            slug: field_2,
            tags: field_3,
            template_name: field_4,
            template_version: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateAppInstanceCrdRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "custom_domains", &self.custom_domains)?;
        crate::models::codec::put_some(out, "parameters", &self.parameters)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        out.put("template_name", &self.template_name)?;
        out.put("template_version", &self.template_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateAppInstanceCrdRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateAppInstanceCrdRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
