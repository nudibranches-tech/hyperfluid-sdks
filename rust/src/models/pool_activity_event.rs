// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PoolActivityEvent {
    pub client_id: Option<String>,

    pub error: Option<String>,

    pub kind: String,

    /// Milliseconds since the epoch.
    pub time: i64,

    pub user_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PoolActivityEvent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<String>, time: i64) -> Self {
        Self {
            client_id: None,
            error: None,
            kind: kind.into(),
            time,
            user_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PoolActivityEvent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("client_id")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("time")?;
        let field_4 = fields.optional("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            error: field_1,
            kind: field_2,
            time: field_3,
            user_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PoolActivityEvent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("kind", &self.kind)?;
        out.put("time", &self.time)?;
        crate::models::codec::put_some(out, "user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PoolActivityEvent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PoolActivityEvent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
