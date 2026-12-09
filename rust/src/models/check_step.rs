// this file is @generated
use super::outcome::Outcome;

/// One step of a check as it ran: the request the console sent and what the app answered.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CheckStep {
    /// `GET`, `POST` or `PATCH`.
    pub method: String,

    pub outcome: Outcome,

    pub path: String,

    /// The JSON body sent, cut short; absent on a `GET`.
    pub request: Option<String>,

    /// The body the app answered, cut short, or why there was no answer.
    pub response: Option<String>,

    /// The HTTP status the app answered; absent when it did not answer.
    pub status: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CheckStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        method: impl Into<String>,
        outcome: impl Into<Outcome>,
        path: impl Into<String>,
    ) -> Self {
        Self {
            method: method.into(),
            outcome: outcome.into(),
            path: path.into(),
            request: None,
            response: None,
            status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CheckStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("method")?;
        let field_1 = fields.required("outcome")?;
        let field_2 = fields.required("path")?;
        let field_3 = fields.optional("request")?;
        let field_4 = fields.optional("response")?;
        let field_5 = fields.optional("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            method: field_0,
            outcome: field_1,
            path: field_2,
            request: field_3,
            response: field_4,
            status: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CheckStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("method", &self.method)?;
        out.put("outcome", &self.outcome)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "request", &self.request)?;
        crate::models::codec::put_some(out, "response", &self.response)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CheckStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CheckStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
