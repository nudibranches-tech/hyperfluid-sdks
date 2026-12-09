// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct Example {
    pub given: String,

    pub id: String,

    /// The need this example shows.
    pub need: String,

    /// The rules it exercises.
    pub rules: Vec<String>,

    pub then: String,

    pub when: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Example {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        given: impl Into<String>,
        id: impl Into<String>,
        need: impl Into<String>,
        rules: Vec<String>,
        then: impl Into<String>,
        when: impl Into<String>,
    ) -> Self {
        Self {
            given: given.into(),
            id: id.into(),
            need: need.into(),
            rules,
            then: then.into(),
            when: when.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Example {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("given")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("need")?;
        let field_3 = fields.required("rules")?;
        let field_4 = fields.required("then")?;
        let field_5 = fields.required("when")?;
        let rest = fields.rest()?;
        Ok(Self {
            given: field_0,
            id: field_1,
            need: field_2,
            rules: field_3,
            then: field_4,
            when: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Example {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("given", &self.given)?;
        out.put("id", &self.id)?;
        out.put("need", &self.need)?;
        out.put("rules", &self.rules)?;
        out.put("then", &self.then)?;
        out.put("when", &self.when)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Example {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Example {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
