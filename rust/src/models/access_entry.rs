// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct AccessEntry {
    /// `read`, `create`, `update` or a transition of the entity.
    pub actions: Vec<String>,

    pub entity: String,

    pub id: String,

    pub role: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actions: Vec<String>,
        entity: impl Into<String>,
        id: impl Into<String>,
        role: impl Into<String>,
    ) -> Self {
        Self {
            actions,
            entity: entity.into(),
            id: id.into(),
            role: role.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actions")?;
        let field_1 = fields.required("entity")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("role")?;
        let rest = fields.rest()?;
        Ok(Self {
            actions: field_0,
            entity: field_1,
            id: field_2,
            role: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actions", &self.actions)?;
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("role", &self.role)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
