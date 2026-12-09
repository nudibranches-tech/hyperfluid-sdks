// this file is @generated

/// Who may reach what the environment runs, against what the Spec's Access items ask.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessFacts {
    /// A sign-in stands in front of the app. The only template has none: false until it does.
    pub sign_in: bool,

    /// The Access items of the Spec version the pinned release is made of: none is enforced while
    /// there is no sign-in.
    pub spec_access: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessFacts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(sign_in: bool, spec_access: i32) -> Self {
        Self {
            sign_in,
            spec_access,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessFacts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("sign_in")?;
        let field_1 = fields.required("spec_access")?;
        let rest = fields.rest()?;
        Ok(Self {
            sign_in: field_0,
            spec_access: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessFacts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("sign_in", &self.sign_in)?;
        out.put("spec_access", &self.spec_access)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessFacts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessFacts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
