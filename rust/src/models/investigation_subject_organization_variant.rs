// this file is @generated

/// The organization-wide logs view (editors only, like the route).
#[derive(Clone, Debug, PartialEq)]
pub struct InvestigationSubjectOrganizationVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvestigationSubjectOrganizationVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "organization".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvestigationSubjectOrganizationVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvestigationSubjectOrganizationVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvestigationSubjectOrganizationVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvestigationSubjectOrganizationVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `organization`.
impl Default for InvestigationSubjectOrganizationVariant {
    fn default() -> Self {
        Self {
            kind: "organization".into(),
            extra: serde_json::Map::new(),
        }
    }
}
