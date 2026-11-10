// this file is @generated

/// One line of the org overview: the total across the organization plus the
/// slugs of the harbors that hold at least one. `harbors` is empty and
/// `is_org_wide` is `true` for resources that are not harbor-scoped (pipelines,
/// dashboards, model servings) — their list pages are org-wide, so the home
/// card links into the currently selected harbor.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceOverviewResponse {
    /// Total across the organization.
    pub count: i64,

    /// Distinct slugs of the harbors holding at least one (empty when org-wide).
    pub harbors: Vec<String>,

    /// `true` for org-wide resources with no harbor association.
    pub is_org_wide: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceOverviewResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(count: i64, harbors: Vec<String>, is_org_wide: bool) -> Self {
        Self {
            count,
            harbors,
            is_org_wide,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceOverviewResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("count")?;
        let field_1 = fields.required("harbors")?;
        let field_2 = fields.required("is_org_wide")?;
        let rest = fields.rest()?;
        Ok(Self {
            count: field_0,
            harbors: field_1,
            is_org_wide: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceOverviewResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("count", &self.count)?;
        out.put("harbors", &self.harbors)?;
        out.put("is_org_wide", &self.is_org_wide)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceOverviewResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceOverviewResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
