// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaBrokerNode {
    pub host: String,

    pub id: i32,

    pub port: i32,

    pub rack: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaBrokerNode {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(host: impl Into<String>, id: i32, port: i32) -> Self {
        Self {
            host: host.into(),
            id,
            port,
            rack: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaBrokerNode {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("host")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("port")?;
        let field_3 = fields.optional("rack")?;
        let rest = fields.rest()?;
        Ok(Self {
            host: field_0,
            id: field_1,
            port: field_2,
            rack: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaBrokerNode {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("host", &self.host)?;
        out.put("id", &self.id)?;
        out.put("port", &self.port)?;
        crate::models::codec::put_some(out, "rack", &self.rack)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaBrokerNode {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaBrokerNode {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
