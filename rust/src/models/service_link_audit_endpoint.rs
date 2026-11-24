// this file is @generated

/// One end of an audited service link: the kind as its wire string, the name,
/// and the UID of the live object the console authorised (`None` for the kinds
/// whose objects the console does not pin).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceLinkAuditEndpoint {
    pub kind: String,

    pub name: String,

    pub uid: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkAuditEndpoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            uid: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceLinkAuditEndpoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("uid")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            uid: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceLinkAuditEndpoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "uid", &self.uid)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceLinkAuditEndpoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceLinkAuditEndpoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
