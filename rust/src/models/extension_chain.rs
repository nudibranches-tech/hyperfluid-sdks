// this file is @generated

/// How many times the slot was lengthened and for how long in all, inside the
/// window the extension cap counts (D-C2-8).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExtensionChain {
    pub count: i32,

    pub cumulative_hours: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExtensionChain {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i32, cumulative_hours: i32) -> Self {
        Self {
            count,
            cumulative_hours,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExtensionChain {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("cumulative_hours")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            cumulative_hours: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExtensionChain {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("cumulative_hours", &self.cumulative_hours)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExtensionChain {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExtensionChain {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
