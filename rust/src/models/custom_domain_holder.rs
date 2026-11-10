// this file is @generated

/// Who holds an FQDN. Identity is filled in only for holders in the caller's own org.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomDomainHolder {
    /// Slug of the holding app. `None` for holders in another organization.
    pub app_slug: Option<String>,

    /// Console id of the holding app. `None` for holders in another organization.
    pub container_app_id: Option<uuid::Uuid>,

    /// Harbor the holding app lives in, needed to link to it. `None` for holders in
    /// another organization.
    pub harbor_slug: Option<String>,

    /// True when the holding app belongs to the caller's organization.
    pub same_organization: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomDomainHolder {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(same_organization: bool) -> Self {
        Self {
            app_slug: None,
            container_app_id: None,
            harbor_slug: None,
            same_organization,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomDomainHolder {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("app_slug")?;
        let field_1 = fields.optional("container_app_id")?;
        let field_2 = fields.optional("harbor_slug")?;
        let field_3 = fields.required("same_organization")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_slug: field_0,
            container_app_id: field_1,
            harbor_slug: field_2,
            same_organization: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomDomainHolder {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app_slug", &self.app_slug)?;
        crate::models::codec::put_some(out, "container_app_id", &self.container_app_id)?;
        crate::models::codec::put_some(out, "harbor_slug", &self.harbor_slug)?;
        out.put("same_organization", &self.same_organization)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomDomainHolder {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomDomainHolder {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
