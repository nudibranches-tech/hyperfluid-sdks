// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DroppedDestinationDto {
    pub count: i64,

    pub destination: String,

    /// `fqdn` | `cidr`.
    pub kind: String,

    pub last_seen: String,

    pub port: Option<i32>,

    pub protocol: Option<String>,

    pub resource_kind: Option<String>,

    pub resource_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DroppedDestinationDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        count: i64,
        destination: impl Into<String>,
        kind: impl Into<String>,
        last_seen: impl Into<String>,
    ) -> Self {
        Self {
            count,
            destination: destination.into(),
            kind: kind.into(),
            last_seen: last_seen.into(),
            port: None,
            protocol: None,
            resource_kind: None,
            resource_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DroppedDestinationDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("destination")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("last_seen")?;
        let field_4 = fields.optional("port")?;
        let field_5 = fields.optional("protocol")?;
        let field_6 = fields.optional("resource_kind")?;
        let field_7 = fields.optional("resource_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            destination: field_1,
            kind: field_2,
            last_seen: field_3,
            port: field_4,
            protocol: field_5,
            resource_kind: field_6,
            resource_name: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DroppedDestinationDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("destination", &self.destination)?;
        out.put("kind", &self.kind)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        crate::models::codec::put_some(out, "protocol", &self.protocol)?;
        crate::models::codec::put_some(out, "resource_kind", &self.resource_kind)?;
        crate::models::codec::put_some(out, "resource_name", &self.resource_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DroppedDestinationDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DroppedDestinationDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
