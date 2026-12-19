// this file is @generated

/// A role a member holds on environments, for the members lists: the role, how many
/// environments it applies to and the first few by name.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScopedRoleSummary {
    pub environment_count: i32,

    /// The first three, by name.
    pub environment_names: Vec<String>,

    pub role_id: uuid::Uuid,

    pub role_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScopedRoleSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        environment_count: i32,
        environment_names: Vec<String>,
        role_id: uuid::Uuid,
        role_name: impl Into<String>,
    ) -> Self {
        Self {
            environment_count,
            environment_names,
            role_id,
            role_name: role_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScopedRoleSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("environment_count")?;
        let field_1 = fields.required("environment_names")?;
        let field_2 = fields.required("role_id")?;
        let field_3 = fields.required("role_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            environment_count: field_0,
            environment_names: field_1,
            role_id: field_2,
            role_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScopedRoleSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("environment_count", &self.environment_count)?;
        out.put("environment_names", &self.environment_names)?;
        out.put("role_id", &self.role_id)?;
        out.put("role_name", &self.role_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScopedRoleSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScopedRoleSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
