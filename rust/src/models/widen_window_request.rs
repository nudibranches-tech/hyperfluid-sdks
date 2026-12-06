// this file is @generated

/// Raise the window the tools may read for the next turn.
#[derive(Clone, Debug, PartialEq)]
pub struct WidenWindowRequest {
    /// 1 to 24.
    pub hours: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WidenWindowRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(hours: i32) -> Self {
        Self {
            hours,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WidenWindowRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("hours")?;
        let rest = fields.rest()?;
        Ok(Self {
            hours: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WidenWindowRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("hours", &self.hours)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WidenWindowRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WidenWindowRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
