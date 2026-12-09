// this file is @generated
use super::{
    draft_capability::DraftCapability, draft_version::DraftVersion, journey::Journey,
    spec_role::SpecRole, term::Term,
};

/// A drafted Spec, by capability: the files a Change writes are per capability, which a flat
/// `Spec` cannot say.
#[derive(Clone, Debug, PartialEq)]
pub struct DraftSpec {
    pub capabilities: Vec<DraftCapability>,

    /// The ordered steps a Role takes through Needs and Screens (`project.md`'s Journeys).
    pub journeys: Option<Vec<Journey>>,

    /// Who uses the product (`project.md`'s Roles, ADR-0060 D14).
    pub roles: Option<Vec<SpecRole>>,

    /// The words of the product (`project.md`'s Vocabulary).
    pub terms: Option<Vec<Term>>,

    /// The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
    /// written to the repository: a product is created from one version, the others are kept
    /// beside it ([`super::versions::NextVersion`]).
    pub versions: Option<Vec<DraftVersion>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(capabilities: Vec<DraftCapability>) -> Self {
        Self {
            capabilities,
            journeys: None,
            roles: None,
            terms: None,
            versions: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `journeys`.
    #[must_use]
    pub fn journeys(mut self, journeys: impl Into<Vec<Journey>>) -> Self {
        self.journeys = Some(journeys.into());
        self
    }

    /// Sets `roles`.
    #[must_use]
    pub fn roles(mut self, roles: impl Into<Vec<SpecRole>>) -> Self {
        self.roles = Some(roles.into());
        self
    }

    /// Sets `terms`.
    #[must_use]
    pub fn terms(mut self, terms: impl Into<Vec<Term>>) -> Self {
        self.terms = Some(terms.into());
        self
    }

    /// Sets `versions`.
    #[must_use]
    pub fn versions(mut self, versions: impl Into<Vec<DraftVersion>>) -> Self {
        self.versions = Some(versions.into());
        self
    }
}

impl crate::models::codec::Decode for DraftSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capabilities")?;
        let field_1 = fields.optional("journeys")?;
        let field_2 = fields.optional("roles")?;
        let field_3 = fields.optional("terms")?;
        let field_4 = fields.optional("versions")?;
        let rest = fields.rest()?;
        Ok(Self {
            capabilities: field_0,
            journeys: field_1,
            roles: field_2,
            terms: field_3,
            versions: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capabilities", &self.capabilities)?;
        crate::models::codec::put_some(out, "journeys", &self.journeys)?;
        crate::models::codec::put_some(out, "roles", &self.roles)?;
        crate::models::codec::put_some(out, "terms", &self.terms)?;
        crate::models::codec::put_some(out, "versions", &self.versions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
