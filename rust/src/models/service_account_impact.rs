// this file is @generated
use super::person_name::PersonName;

/// The service account a `service_account_access` request is for.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceAccountImpact {
    /// Members who can use the account's credentials or change it.
    pub can_act_as: i32,

    pub id: uuid::Uuid,

    pub name: String,

    pub sponsor: Option<PersonName>,

    /// Today's allows of the sponsor cover everything the request asks, for
    /// as long as it asks.
    pub within_sponsor_access: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceAccountImpact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        can_act_as: i32,
        id: uuid::Uuid,
        name: impl Into<String>,
        within_sponsor_access: bool,
    ) -> Self {
        Self {
            can_act_as,
            id,
            name: name.into(),
            sponsor: None,
            within_sponsor_access,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceAccountImpact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("can_act_as")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.optional("sponsor")?;
        let field_4 = fields.required("within_sponsor_access")?;
        let rest = fields.rest()?;
        Ok(Self {
            can_act_as: field_0,
            id: field_1,
            name: field_2,
            sponsor: field_3,
            within_sponsor_access: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceAccountImpact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("can_act_as", &self.can_act_as)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "sponsor", &self.sponsor)?;
        out.put("within_sponsor_access", &self.within_sponsor_access)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceAccountImpact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceAccountImpact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
