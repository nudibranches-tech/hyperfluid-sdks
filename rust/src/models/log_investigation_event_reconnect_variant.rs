// this file is @generated

/// The server closes a stream after its configured lifetime; the client
/// resumes after `after_seq`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LogInvestigationEventReconnectVariant {
    pub after_seq: i64,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LogInvestigationEventReconnectVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(after_seq: i64) -> Self {
        Self {
            after_seq,
            kind: "reconnect".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LogInvestigationEventReconnectVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("after_seq")?;
        let field_1 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            after_seq: field_0,
            kind: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LogInvestigationEventReconnectVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("after_seq", &self.after_seq)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LogInvestigationEventReconnectVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LogInvestigationEventReconnectVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
