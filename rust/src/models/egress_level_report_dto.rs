// this file is @generated

/// What reading a level's own list left out.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressLevelReportDto {
    /// Entries that do not validate, or whose expiry cannot be read.
    pub invalid: Vec<String>,

    /// References to a platform rule that does not exist or does not apply.
    pub missing_platform_rules: Vec<String>,

    /// Entries the level above does not cover (they open nothing).
    pub not_covered: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressLevelReportDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        invalid: Vec<String>,
        missing_platform_rules: Vec<String>,
        not_covered: Vec<String>,
    ) -> Self {
        Self {
            invalid,
            missing_platform_rules,
            not_covered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressLevelReportDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("invalid")?;
        let field_1 = fields.required("missing_platform_rules")?;
        let field_2 = fields.required("not_covered")?;
        let rest = fields.rest()?;
        Ok(Self {
            invalid: field_0,
            missing_platform_rules: field_1,
            not_covered: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressLevelReportDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("invalid", &self.invalid)?;
        out.put("missing_platform_rules", &self.missing_platform_rules)?;
        out.put("not_covered", &self.not_covered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressLevelReportDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressLevelReportDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
