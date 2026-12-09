// this file is @generated
use super::{journey::Journey, spec_role::SpecRole, term::Term};

/// The human-facing half of a product's Spec that is not a feature's: its Roles, Journeys and
/// Vocabulary, and the languages it speaks.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ProductSpec {
    pub journeys: Option<Vec<Journey>>,

    /// The languages the product declares (`languages: [en, fr]` in `project.md`'s front matter).
    pub languages: Option<Vec<String>>,

    pub roles: Option<Vec<SpecRole>>,

    pub terms: Option<Vec<Term>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductSpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            journeys: None,
            languages: None,
            roles: None,
            terms: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("journeys")?;
        let field_1 = fields.optional("languages")?;
        let field_2 = fields.optional("roles")?;
        let field_3 = fields.optional("terms")?;
        let rest = fields.rest()?;
        Ok(Self {
            journeys: field_0,
            languages: field_1,
            roles: field_2,
            terms: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "journeys", &self.journeys)?;
        crate::models::codec::put_some(out, "languages", &self.languages)?;
        crate::models::codec::put_some(out, "roles", &self.roles)?;
        crate::models::codec::put_some(out, "terms", &self.terms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
