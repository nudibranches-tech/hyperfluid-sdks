// this file is @generated

/// A saved New product: its id (the one its pages' URLs carry), its name, the workshop's state,
/// and, once an app was created from it, that app.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SavedProductDraft {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub form: std::collections::HashMap<String, serde_json::Value>,

    pub id: uuid::Uuid,

    pub name: String,

    /// The app created from it. A draft used for an app is kept (which conversation an app came
    /// from), and its pages send on to the app's.
    pub product_id: Option<uuid::Uuid>,

    pub saved_at: chrono::DateTime<chrono::Utc>,

    /// When the app was created from it; absent while it is a draft in progress.
    pub used_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SavedProductDraft {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        form: std::collections::HashMap<String, serde_json::Value>,
        id: uuid::Uuid,
        name: impl Into<String>,
        saved_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            form,
            id,
            name: name.into(),
            product_id: None,
            saved_at,
            used_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SavedProductDraft {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("form")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("product_id")?;
        let field_5 = fields.required("saved_at")?;
        let field_6 = fields.optional("used_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            form: field_1,
            id: field_2,
            name: field_3,
            product_id: field_4,
            saved_at: field_5,
            used_at: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SavedProductDraft {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("form", &self.form)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "product_id", &self.product_id)?;
        out.put("saved_at", &self.saved_at)?;
        crate::models::codec::put_some(out, "used_at", &self.used_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SavedProductDraft {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SavedProductDraft {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
