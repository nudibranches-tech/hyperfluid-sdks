// this file is @generated

/// One check over the renders: "Contrast · 1 finding", or not run.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DesignCheck {
    /// `contrast`, `keyboard`, `tokens`, `translations`, `vocabulary`.
    pub check: String,

    pub findings: i32,

    /// The capture ran it: false while nothing was captured (shown "—").
    pub ran: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(check: impl Into<String>, findings: i32, ran: bool) -> Self {
        Self {
            check: check.into(),
            findings,
            ran,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("check")?;
        let field_1 = fields.required("findings")?;
        let field_2 = fields.required("ran")?;
        let rest = fields.rest()?;
        Ok(Self {
            check: field_0,
            findings: field_1,
            ran: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("check", &self.check)?;
        out.put("findings", &self.findings)?;
        out.put("ran", &self.ran)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
