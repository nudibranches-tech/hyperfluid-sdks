// this file is @generated

/// One log line the user selected.
#[derive(Clone, Debug, PartialEq)]
pub struct SelectedLogLine {
    pub container: Option<String>,

    pub message: String,

    pub pod: Option<String>,

    pub stream: Option<String>,

    pub ts: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SelectedLogLine {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>, ts: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            container: None,
            message: message.into(),
            pod: None,
            stream: None,
            ts,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `container`.
    #[must_use]
    pub fn container(mut self, container: impl Into<String>) -> Self {
        self.container = Some(container.into());
        self
    }

    /// Sets `pod`.
    #[must_use]
    pub fn pod(mut self, pod: impl Into<String>) -> Self {
        self.pod = Some(pod.into());
        self
    }

    /// Sets `stream`.
    #[must_use]
    pub fn stream(mut self, stream: impl Into<String>) -> Self {
        self.stream = Some(stream.into());
        self
    }
}

impl crate::models::codec::Decode for SelectedLogLine {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container")?;
        let field_1 = fields.required("message")?;
        let field_2 = fields.optional("pod")?;
        let field_3 = fields.optional("stream")?;
        let field_4 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            message: field_1,
            pod: field_2,
            stream: field_3,
            ts: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SelectedLogLine {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container", &self.container)?;
        out.put("message", &self.message)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        crate::models::codec::put_some(out, "stream", &self.stream)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SelectedLogLine {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SelectedLogLine {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
