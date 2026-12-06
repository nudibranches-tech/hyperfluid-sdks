// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct RenewAccessRequestBody {
    /// Hours the access lasts from the moment the renewal is applied, 1 to 720.
    pub duration_hours: i32,

    /// Why the access is still needed, 1 to 2000 characters. Shown to the
    /// approvers in the console; never copied into an email or the audit log.
    pub justification: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RenewAccessRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(duration_hours: i32, justification: impl Into<String>) -> Self {
        Self {
            duration_hours,
            justification: justification.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RenewAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("duration_hours")?;
        let field_1 = fields.required("justification")?;
        let rest = fields.rest()?;
        Ok(Self {
            duration_hours: field_0,
            justification: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RenewAccessRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("duration_hours", &self.duration_hours)?;
        out.put("justification", &self.justification)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RenewAccessRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RenewAccessRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
