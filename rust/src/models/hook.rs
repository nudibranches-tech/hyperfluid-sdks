// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct Hook {
    pub entity: String,

    pub id: String,

    /// `create`, `update` or `transition:<id>`.
    pub on: String,

    /// The rule it enforces.
    pub rule: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Hook {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entity: impl Into<String>,
        id: impl Into<String>,
        on: impl Into<String>,
        rule: impl Into<String>,
    ) -> Self {
        Self {
            entity: entity.into(),
            id: id.into(),
            on: on.into(),
            rule: rule.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Hook {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entity")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("on")?;
        let field_3 = fields.required("rule")?;
        let rest = fields.rest()?;
        Ok(Self {
            entity: field_0,
            id: field_1,
            on: field_2,
            rule: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Hook {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entity", &self.entity)?;
        out.put("id", &self.id)?;
        out.put("on", &self.on)?;
        out.put("rule", &self.rule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Hook {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Hook {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
