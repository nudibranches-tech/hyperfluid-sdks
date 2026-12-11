// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct OrganizationCreate {
    pub domains: Option<Vec<String>>,

    pub name: String,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationCreate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            domains: None,
            name: name.into(),
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `domains`.
    #[must_use]
    pub fn domains(mut self, domains: impl Into<Vec<String>>) -> Self {
        self.domains = Some(domains.into());
        self
    }
}

impl crate::models::codec::Decode for OrganizationCreate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("domains")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            domains: field_0,
            name: field_1,
            slug: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationCreate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "domains", &self.domains)?;
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationCreate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationCreate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
