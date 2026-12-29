// this file is @generated

/// What the platform tag vocabulary requires for one tag.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TagCertificationRequirement {
    /// Certifications a site needs to serve a request carrying the tag.
    pub certifications: Vec<String>,

    pub tag: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TagCertificationRequirement {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(certifications: Vec<String>, tag: impl Into<String>) -> Self {
        Self {
            certifications,
            tag: tag.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TagCertificationRequirement {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("certifications")?;
        let field_1 = fields.required("tag")?;
        let rest = fields.rest()?;
        Ok(Self {
            certifications: field_0,
            tag: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TagCertificationRequirement {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("certifications", &self.certifications)?;
        out.put("tag", &self.tag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TagCertificationRequirement {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TagCertificationRequirement {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
