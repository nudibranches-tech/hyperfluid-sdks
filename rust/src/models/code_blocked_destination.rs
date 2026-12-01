// this file is @generated

/// A destination the sandbox's egress policy refused.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeBlockedDestination {
    pub count: i64,

    /// A host name when DNS revealed it, else an address or a Cilium
    /// identity.
    pub destination: String,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    pub port: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeBlockedDestination {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        destination: impl Into<String>,
        last_seen: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            count,
            destination: destination.into(),
            last_seen,
            port: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeBlockedDestination {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("last_seen")?;
        let field_3 = fields.optional("port")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            destination: field_1,
            last_seen: field_2,
            port: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeBlockedDestination {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("destination", &self.destination)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeBlockedDestination {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeBlockedDestination {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
