// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FixableCounts {
    pub critical: i32,

    pub high: i32,

    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FixableCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(critical: i32, high: i32, total: i32) -> Self {
        Self {
            critical,
            high,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FixableCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical")?;
        let field_1 = fields.required("high")?;
        let field_2 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical: field_0,
            high: field_1,
            total: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FixableCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical", &self.critical)?;
        out.put("high", &self.high)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FixableCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FixableCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
