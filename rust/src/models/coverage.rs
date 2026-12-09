// this file is @generated

/// "Examples passing p / n": how many Examples the latest evidence at the Spec version (the
/// version's Build tests and the Staging checks) passes, fails, or never ran; beside it, the
/// Rules no Example exercises and no hook enforces, and the Access entries nothing enforces.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Coverage {
    pub access_not_enforced: i32,

    pub examples: i32,

    pub failing: i32,

    pub not_tested: i32,

    pub passing: i32,

    pub rules_not_covered: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Coverage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_not_enforced: i32,
        examples: i32,
        failing: i32,
        not_tested: i32,
        passing: i32,
        rules_not_covered: i32,
    ) -> Self {
        Self {
            access_not_enforced,
            examples,
            failing,
            not_tested,
            passing,
            rules_not_covered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Coverage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_not_enforced")?;
        let field_1 = fields.required("examples")?;
        let field_2 = fields.required("failing")?;
        let field_3 = fields.required("not_tested")?;
        let field_4 = fields.required("passing")?;
        let field_5 = fields.required("rules_not_covered")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_not_enforced: field_0,
            examples: field_1,
            failing: field_2,
            not_tested: field_3,
            passing: field_4,
            rules_not_covered: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Coverage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_not_enforced", &self.access_not_enforced)?;
        out.put("examples", &self.examples)?;
        out.put("failing", &self.failing)?;
        out.put("not_tested", &self.not_tested)?;
        out.put("passing", &self.passing)?;
        out.put("rules_not_covered", &self.rules_not_covered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Coverage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Coverage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
