// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct Transition {
    pub from: Vec<String>,

    pub id: String,

    pub label: String,

    pub to: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Transition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: Vec<String>,
        id: impl Into<String>,
        label: impl Into<String>,
        to: impl Into<String>,
    ) -> Self {
        Self {
            from,
            id: id.into(),
            label: label.into(),
            to: to.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Transition {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("label")?;
        let field_3 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            id: field_1,
            label: field_2,
            to: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Transition {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("id", &self.id)?;
        out.put("label", &self.label)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Transition {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Transition {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
