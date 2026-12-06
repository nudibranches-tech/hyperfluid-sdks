// this file is @generated

/// One of the SFTP conditions the operator sets (`SftpReady`, `SftpExposed`).
/// The console turns `reason` into its own words. The operator's message is
/// left out: it names the platform's Helm keys, Gateway and port range, which
/// are the platform operator's business, not the organization's (ADR-0067 D9).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpConditionView {
    pub last_transition_time: Option<chrono::DateTime<chrono::Utc>>,

    pub reason: Option<String>,

    /// "True" | "False" | "Unknown".
    pub status: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpConditionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(status: impl Into<String>, r#type: impl Into<String>) -> Self {
        Self {
            last_transition_time: None,
            reason: None,
            status: status.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpConditionView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("last_transition_time")?;
        let field_1 = fields.optional("reason")?;
        let field_2 = fields.required("status")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            last_transition_time: field_0,
            reason: field_1,
            status: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpConditionView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "last_transition_time", &self.last_transition_time)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("status", &self.status)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpConditionView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpConditionView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
