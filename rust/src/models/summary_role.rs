// this file is @generated
use super::scope_kind::ScopeKind;

/// One line of an invitation's summary: small, no ids.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SummaryRole {
    /// Environments the role applies to; 0 for the whole organization.
    pub environment_count: i32,

    /// The first three, by name. Empty on the public preview.
    pub environment_names: Vec<String>,

    /// The role is the default one of a legacy invitation that named none.
    pub implicit_default: Option<bool>,

    pub role_name: String,

    pub scope: ScopeKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SummaryRole {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        environment_count: i32,
        environment_names: Vec<String>,
        role_name: impl Into<String>,
        scope: impl Into<ScopeKind>,
    ) -> Self {
        Self {
            environment_count,
            environment_names,
            implicit_default: None,
            role_name: role_name.into(),
            scope: scope.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SummaryRole {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("environment_count")?;
        let field_1 = fields.required("environment_names")?;
        let field_2 = fields.optional("implicit_default")?;
        let field_3 = fields.required("role_name")?;
        let field_4 = fields.required("scope")?;
        let rest = fields.rest()?;
        Ok(Self {
            environment_count: field_0,
            environment_names: field_1,
            implicit_default: field_2,
            role_name: field_3,
            scope: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SummaryRole {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("environment_count", &self.environment_count)?;
        out.put("environment_names", &self.environment_names)?;
        crate::models::codec::put_some(out, "implicit_default", &self.implicit_default)?;
        out.put("role_name", &self.role_name)?;
        out.put("scope", &self.scope)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SummaryRole {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SummaryRole {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
