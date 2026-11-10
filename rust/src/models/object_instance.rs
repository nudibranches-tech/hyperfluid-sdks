// this file is @generated

/// One resolved row of an object type's backing table, keyed by property
/// `api_name` (not physical column) so the shape matches the semantic model.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObjectInstance {
    /// Value of the primary-key column for this row — the handle used to fetch
    /// this instance or traverse a link from it.
    pub primary_key: serde_json::Value,

    /// `property api_name -> value` for every source-column-mapped property.
    pub properties: serde_json::Value,

    /// The `is_title` property's value when the object type designates one — a
    /// human label for the instance (e.g. a patient's name).
    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectInstance {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(primary_key: serde_json::Value, properties: serde_json::Value) -> Self {
        Self {
            primary_key,
            properties,
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObjectInstance {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("primary_key")?;
        let field_1 = fields.required("properties")?;
        let field_2 = fields.optional("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            primary_key: field_0,
            properties: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectInstance {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("primary_key", &self.primary_key)?;
        out.put("properties", &self.properties)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectInstance {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectInstance {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
