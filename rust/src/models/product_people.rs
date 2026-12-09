// this file is @generated
use super::{product_person::ProductPerson, team::Team};

/// Who is on a product: the people of its two teams.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductPeople {
    pub owner_team: Option<Team>,

    /// The people of the owner team, then the technical team's.
    pub people: Vec<ProductPerson>,

    pub technical_team: Option<Team>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductPeople {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(people: Vec<ProductPerson>) -> Self {
        Self {
            owner_team: None,
            people,
            technical_team: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductPeople {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("owner_team")?;
        let field_1 = fields.required("people")?;
        let field_2 = fields.optional("technical_team")?;
        let rest = fields.rest()?;
        Ok(Self {
            owner_team: field_0,
            people: field_1,
            technical_team: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductPeople {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "owner_team", &self.owner_team)?;
        out.put("people", &self.people)?;
        crate::models::codec::put_some(out, "technical_team", &self.technical_team)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductPeople {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductPeople {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
