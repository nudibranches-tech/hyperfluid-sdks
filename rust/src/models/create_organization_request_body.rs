// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateOrganizationRequestBody {
    pub name: String,

    pub quota_profile_slug: Option<Option<String>>,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateOrganizationRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            quota_profile_slug: None,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `quota_profile_slug`.
    #[must_use]
    pub fn quota_profile_slug(mut self, quota_profile_slug: impl Into<String>) -> Self {
        self.quota_profile_slug = Some(Some(quota_profile_slug.into()));
        self
    }

    /// Sends `quota_profile_slug` as `null`, clearing it.
    #[must_use]
    pub fn clear_quota_profile_slug(mut self) -> Self {
        self.quota_profile_slug = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateOrganizationRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.nullable("quota_profile_slug")?;
        let field_2 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            quota_profile_slug: field_1,
            slug: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateOrganizationRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "quota_profile_slug", &self.quota_profile_slug)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateOrganizationRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateOrganizationRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
