// this file is @generated
use super::{
    organization_connection::OrganizationConnection, organization_domain::OrganizationDomain,
    organization_policies::OrganizationPolicies,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomerOrganization {
    pub connection: Option<OrganizationConnection>,

    pub domains: Vec<OrganizationDomain>,

    pub id: String,

    pub members: i64,

    pub name: String,

    pub policies: OrganizationPolicies,

    pub slug: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomerOrganization {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        domains: Vec<OrganizationDomain>,
        id: impl Into<String>,
        members: i64,
        name: impl Into<String>,
        policies: OrganizationPolicies,
        slug: impl Into<String>,
    ) -> Self {
        Self {
            connection: None,
            domains,
            id: id.into(),
            members,
            name: name.into(),
            policies,
            slug: slug.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomerOrganization {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("connection")?;
        let field_1 = fields.required("domains")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("members")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("policies")?;
        let field_6 = fields.required("slug")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            domains: field_1,
            id: field_2,
            members: field_3,
            name: field_4,
            policies: field_5,
            slug: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomerOrganization {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "connection", &self.connection)?;
        out.put("domains", &self.domains)?;
        out.put("id", &self.id)?;
        out.put("members", &self.members)?;
        out.put("name", &self.name)?;
        out.put("policies", &self.policies)?;
        out.put("slug", &self.slug)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomerOrganization {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomerOrganization {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
