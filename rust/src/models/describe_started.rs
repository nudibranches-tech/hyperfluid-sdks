// this file is @generated

/// The describe Change opened.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeStarted {
    pub change_id: uuid::Uuid,

    pub number: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeStarted {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change_id: uuid::Uuid, number: i32) -> Self {
        Self {
            change_id,
            number,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeStarted {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change_id")?;
        let field_1 = fields.required("number")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            number: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeStarted {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change_id", &self.change_id)?;
        out.put("number", &self.number)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeStarted {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeStarted {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
