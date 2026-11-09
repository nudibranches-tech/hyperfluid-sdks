// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogEntryDto {
    pub container: Option<String>,

    pub message: String,

    pub namespace: Option<String>,

    pub pod: Option<String>,

    /// `stdout` | `stderr`.
    pub stream: Option<String>,

    /// RFC3339 timestamp.
    pub ts: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogEntryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, ts: impl Into<String>) -> Self {
        Self {
            container: None,
            message: message.into(),
            namespace: None,
            pod: None,
            stream: None,
            ts: ts.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogEntryDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container")?;
        let field_1 = fields.required("message")?;
        let field_2 = fields.optional("namespace")?;
        let field_3 = fields.optional("pod")?;
        let field_4 = fields.optional("stream")?;
        let field_5 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            message: field_1,
            namespace: field_2,
            pod: field_3,
            stream: field_4,
            ts: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogEntryDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container", &self.container)?;
        out.put("message", &self.message)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        crate::models::codec::put_some(out, "stream", &self.stream)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogEntryDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogEntryDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
