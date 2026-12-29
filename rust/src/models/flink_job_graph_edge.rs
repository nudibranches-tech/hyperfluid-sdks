// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FlinkJobGraphEdge {
    pub ship_strategy: String,

    pub source: String,

    pub target: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FlinkJobGraphEdge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ship_strategy: impl Into<String>,
        source: impl Into<String>,
        target: impl Into<String>,
    ) -> Self {
        Self {
            ship_strategy: ship_strategy.into(),
            source: source.into(),
            target: target.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FlinkJobGraphEdge {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ship_strategy")?;
        let field_1 = fields.required("source")?;
        let field_2 = fields.required("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            ship_strategy: field_0,
            source: field_1,
            target: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FlinkJobGraphEdge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ship_strategy", &self.ship_strategy)?;
        out.put("source", &self.source)?;
        out.put("target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FlinkJobGraphEdge {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FlinkJobGraphEdge {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
