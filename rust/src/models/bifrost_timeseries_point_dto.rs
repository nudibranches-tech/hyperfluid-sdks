// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostTimeseriesPointDto {
    pub protocol: String,

    pub ts: i64,

    pub value: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostTimeseriesPointDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(protocol: impl Into<String>, ts: i64, value: f64) -> Self {
        Self {
            protocol: protocol.into(),
            ts,
            value,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostTimeseriesPointDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("protocol")?;
        let field_1 = fields.required("ts")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            protocol: field_0,
            ts: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostTimeseriesPointDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("protocol", &self.protocol)?;
        out.put("ts", &self.ts)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostTimeseriesPointDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostTimeseriesPointDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
