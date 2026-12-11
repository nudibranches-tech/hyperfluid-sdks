// this file is @generated
use super::organization_policies::OrganizationPolicies;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct CustomerOrganizationUpdate {
    pub domains: Option<Option<Vec<String>>>,

    pub name: Option<Option<String>>,

    pub policies: Option<Option<OrganizationPolicies>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomerOrganizationUpdate {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            domains: None,
            name: None,
            policies: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `domains`.
    #[must_use]
    pub fn domains(mut self, domains: impl Into<Vec<String>>) -> Self {
        self.domains = Some(Some(domains.into()));
        self
    }

    /// Sends `domains` as `null`, clearing it.
    #[must_use]
    pub fn clear_domains(mut self) -> Self {
        self.domains = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }

    /// Sets `policies`.
    #[must_use]
    pub fn policies(mut self, policies: impl Into<OrganizationPolicies>) -> Self {
        self.policies = Some(Some(policies.into()));
        self
    }

    /// Sends `policies` as `null`, clearing it.
    #[must_use]
    pub fn clear_policies(mut self) -> Self {
        self.policies = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CustomerOrganizationUpdate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("domains")?;
        let field_1 = fields.nullable("name")?;
        let field_2 = fields.nullable("policies")?;
        let rest = fields.rest()?;
        Ok(Self {
            domains: field_0,
            name: field_1,
            policies: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomerOrganizationUpdate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "domains", &self.domains)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::put_some(out, "policies", &self.policies)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomerOrganizationUpdate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomerOrganizationUpdate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
