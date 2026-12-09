// this file is @generated

/// A draft in progress as "My apps" lists it: what it is called and when it was last saved.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductDraftSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub name: String,

    pub saved_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductDraftSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        name: impl Into<String>,
        saved_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            id,
            name: name.into(),
            saved_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductDraftSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("saved_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            id: field_1,
            name: field_2,
            saved_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductDraftSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("saved_at", &self.saved_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductDraftSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductDraftSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
