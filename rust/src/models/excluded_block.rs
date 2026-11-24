// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExcludedBlock {
    pub block: String,

    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExcludedBlock {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(block: impl Into<String>, reason: impl Into<String>) -> Self {
        Self {
            block: block.into(),
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExcludedBlock {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("block")?;
        let field_1 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            block: field_0,
            reason: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExcludedBlock {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("block", &self.block)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExcludedBlock {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExcludedBlock {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
