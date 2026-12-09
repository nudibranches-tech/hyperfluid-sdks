// this file is @generated

/// One step of a written check, as the console will send it: a record an earlier step made is
/// named in the path between braces.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlannedStep {
    /// The fields the answer must hold, as JSON.
    pub expect_fields: Option<String>,

    /// The Rule that must refuse the call.
    pub expect_rule: Option<String>,

    pub expect_status: i32,

    /// `GET`, `POST` or `PATCH`.
    pub method: String,

    pub path: String,

    /// The JSON body sent; absent on a `GET`.
    pub request: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlannedStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(expect_status: i32, method: impl Into<String>, path: impl Into<String>) -> Self {
        Self {
            expect_fields: None,
            expect_rule: None,
            expect_status,
            method: method.into(),
            path: path.into(),
            request: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlannedStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("expect_fields")?;
        let field_1 = fields.optional("expect_rule")?;
        let field_2 = fields.required("expect_status")?;
        let field_3 = fields.required("method")?;
        let field_4 = fields.required("path")?;
        let field_5 = fields.optional("request")?;
        let rest = fields.rest()?;
        Ok(Self {
            expect_fields: field_0,
            expect_rule: field_1,
            expect_status: field_2,
            method: field_3,
            path: field_4,
            request: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlannedStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "expect_fields", &self.expect_fields)?;
        crate::models::codec::put_some(out, "expect_rule", &self.expect_rule)?;
        out.put("expect_status", &self.expect_status)?;
        out.put("method", &self.method)?;
        out.put("path", &self.path)?;
        crate::models::codec::put_some(out, "request", &self.request)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlannedStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlannedStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
