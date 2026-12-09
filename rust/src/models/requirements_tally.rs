// this file is @generated

/// The evidence a release holds for its Spec's Examples, counted from what was recorded, never
/// assumed. A count that was not recorded is absent (the console shows "—"), never 0 and never
/// "all".
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct RequirementsTally {
    /// Examples the sign-off accepted without a check; absent before the sign-off.
    pub accepted_unchecked: Option<i32>,

    /// Examples a Staging check ran against this release, and how many of them passed; absent when
    /// no run of this release was recorded.
    pub checked_on_staging: Option<i32>,

    /// The Examples of the Spec version the release is made of.
    pub examples: Option<i32>,

    pub passing_on_staging: Option<i32>,

    /// Examples with a passing test in the release's Build (W1-C binds tests to Examples; absent
    /// until then).
    pub passing_tests: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequirementsTally {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            accepted_unchecked: None,
            checked_on_staging: None,
            examples: None,
            passing_on_staging: None,
            passing_tests: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequirementsTally {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("accepted_unchecked")?;
        let field_1 = fields.optional("checked_on_staging")?;
        let field_2 = fields.optional("examples")?;
        let field_3 = fields.optional("passing_on_staging")?;
        let field_4 = fields.optional("passing_tests")?;
        let rest = fields.rest()?;
        Ok(Self {
            accepted_unchecked: field_0,
            checked_on_staging: field_1,
            examples: field_2,
            passing_on_staging: field_3,
            passing_tests: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RequirementsTally {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "accepted_unchecked", &self.accepted_unchecked)?;
        crate::models::codec::put_some(out, "checked_on_staging", &self.checked_on_staging)?;
        crate::models::codec::put_some(out, "examples", &self.examples)?;
        crate::models::codec::put_some(out, "passing_on_staging", &self.passing_on_staging)?;
        crate::models::codec::put_some(out, "passing_tests", &self.passing_tests)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequirementsTally {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequirementsTally {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
