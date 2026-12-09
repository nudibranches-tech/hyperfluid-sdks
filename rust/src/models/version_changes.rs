// this file is @generated
use super::{
    coverage::Coverage, item_counts::ItemCounts, resource_change::ResourceChange,
    screen_change::ScreenChange,
};

/// What a version changes since the version in use, as an approver reads it. A `*_before` field is
/// absent on a first version (nothing in use) and present otherwise, equal or not.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VersionChanges {
    pub checks: Coverage,

    /// The parts exposed on their public route, so reachable from outside the organization.
    pub exposed: Vec<String>,

    pub exposed_before: Option<Vec<String>>,

    /// The release Production runs; absent for a first version.
    pub in_use_release_id: Option<uuid::Uuid>,

    pub items: ItemCounts,

    /// The monthly ceiling of the app's model keys in Production, in credits.
    pub monthly_credits: i64,

    pub monthly_credits_before: Option<i64>,

    /// The resources added, removed, or whose model changed.
    pub resources: Vec<ResourceChange>,

    pub screens: Vec<ScreenChange>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VersionChanges {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        checks: Coverage,
        exposed: Vec<String>,
        items: ItemCounts,
        monthly_credits: i64,
        resources: Vec<ResourceChange>,
        screens: Vec<ScreenChange>,
    ) -> Self {
        Self {
            checks,
            exposed,
            exposed_before: None,
            in_use_release_id: None,
            items,
            monthly_credits,
            monthly_credits_before: None,
            resources,
            screens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VersionChanges {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("checks")?;
        let field_1 = fields.required("exposed")?;
        let field_2 = fields.optional("exposed_before")?;
        let field_3 = fields.optional("in_use_release_id")?;
        let field_4 = fields.required("items")?;
        let field_5 = fields.required("monthly_credits")?;
        let field_6 = fields.optional("monthly_credits_before")?;
        let field_7 = fields.required("resources")?;
        let field_8 = fields.required("screens")?;
        let rest = fields.rest()?;
        Ok(Self {
            checks: field_0,
            exposed: field_1,
            exposed_before: field_2,
            in_use_release_id: field_3,
            items: field_4,
            monthly_credits: field_5,
            monthly_credits_before: field_6,
            resources: field_7,
            screens: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VersionChanges {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("checks", &self.checks)?;
        out.put("exposed", &self.exposed)?;
        crate::models::codec::put_some(out, "exposed_before", &self.exposed_before)?;
        crate::models::codec::put_some(out, "in_use_release_id", &self.in_use_release_id)?;
        out.put("items", &self.items)?;
        out.put("monthly_credits", &self.monthly_credits)?;
        crate::models::codec::put_some(
            out,
            "monthly_credits_before",
            &self.monthly_credits_before,
        )?;
        out.put("resources", &self.resources)?;
        out.put("screens", &self.screens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VersionChanges {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VersionChanges {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
